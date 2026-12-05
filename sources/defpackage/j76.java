package defpackage;

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
public abstract class j76 {
    protected final n76 mLifecycleFragment;

    public j76(n76 n76Var) {
        this.mLifecycleFragment = n76Var;
    }

    public static n76 getFragment(i76 i76Var) {
        khd khdVar;
        m0e m0eVar;
        Activity activity = i76Var.a;
        if (activity instanceof ls4) {
            ls4 ls4Var = (ls4) activity;
            WeakHashMap weakHashMap = m0e.m0;
            mt4 u = ls4Var.u();
            WeakHashMap weakHashMap2 = m0e.m0;
            WeakReference weakReference = (WeakReference) weakHashMap2.get(ls4Var);
            if (weakReference != null && (m0eVar = (m0e) weakReference.get()) != null) {
                return m0eVar;
            }
            try {
                m0e m0eVar2 = (m0e) u.D("SLifecycleFragmentImpl");
                if (m0eVar2 == null || m0eVar2.x) {
                    m0eVar2 = new m0e();
                    ie0 ie0Var = new ie0(u);
                    ie0Var.f(0, m0eVar2, "SLifecycleFragmentImpl");
                    ie0Var.e(true, true);
                }
                weakHashMap2.put(ls4Var, new WeakReference(m0eVar2));
                return m0eVar2;
            } catch (ClassCastException e) {
                zt3.f("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e);
                return null;
            }
        }
        WeakHashMap weakHashMap3 = khd.b;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(activity);
        if (weakReference2 != null && (khdVar = (khd) weakReference2.get()) != null) {
            return khdVar;
        }
        try {
            khd khdVar2 = (khd) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
            if (khdVar2 == null || khdVar2.isRemoving()) {
                khdVar2 = new khd();
                activity.getFragmentManager().beginTransaction().add(khdVar2, "LifecycleFragmentImpl").commitAllowingStateLoss();
            }
            weakHashMap3.put(activity, new WeakReference(khdVar2));
            return khdVar2;
        } catch (ClassCastException e2) {
            zt3.f("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e2);
            return null;
        }
    }

    public Activity getActivity() {
        Activity e = this.mLifecycleFragment.e();
        n4f.h(e);
        return e;
    }

    public abstract void onStop();

    public void onDestroy() {
    }

    public void onResume() {
    }

    public void onStart() {
    }

    public void onCreate(Bundle bundle) {
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    public void onActivityResult(int i, int i2, Intent intent) {
    }

    public static n76 getFragment(Activity activity) {
        return getFragment(new i76(activity));
    }

    public static n76 getFragment(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
