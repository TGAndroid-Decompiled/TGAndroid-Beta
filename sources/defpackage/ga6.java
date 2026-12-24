package defpackage;

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
public abstract class ga6 {
    protected final ka6 mLifecycleFragment;

    public ga6(ka6 ka6Var) {
        this.mLifecycleFragment = ka6Var;
    }

    public static ka6 getFragment(fa6 fa6Var) {
        qnd qndVar;
        r6e r6eVar;
        Activity activity = fa6Var.a;
        if (activity instanceof ht4) {
            ht4 ht4Var = (ht4) activity;
            WeakHashMap weakHashMap = r6e.m0;
            iu4 u = ht4Var.u();
            WeakHashMap weakHashMap2 = r6e.m0;
            WeakReference weakReference = (WeakReference) weakHashMap2.get(ht4Var);
            if (weakReference != null && (r6eVar = (r6e) weakReference.get()) != null) {
                return r6eVar;
            }
            try {
                r6e r6eVar2 = (r6e) u.D("SLifecycleFragmentImpl");
                if (r6eVar2 == null || r6eVar2.x) {
                    r6eVar2 = new r6e();
                    te0 te0Var = new te0(u);
                    te0Var.f(0, r6eVar2, "SLifecycleFragmentImpl");
                    te0Var.e(true, true);
                }
                weakHashMap2.put(ht4Var, new WeakReference(r6eVar2));
                return r6eVar2;
            } catch (ClassCastException e) {
                xu3.f("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e);
                return null;
            }
        }
        WeakHashMap weakHashMap3 = qnd.b;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(activity);
        if (weakReference2 != null && (qndVar = (qnd) weakReference2.get()) != null) {
            return qndVar;
        }
        try {
            qnd qndVar2 = (qnd) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
            if (qndVar2 == null || qndVar2.isRemoving()) {
                qndVar2 = new qnd();
                activity.getFragmentManager().beginTransaction().add(qndVar2, "LifecycleFragmentImpl").commitAllowingStateLoss();
            }
            weakHashMap3.put(activity, new WeakReference(qndVar2));
            return qndVar2;
        } catch (ClassCastException e2) {
            xu3.f("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e2);
            return null;
        }
    }

    public Activity getActivity() {
        Activity e = this.mLifecycleFragment.e();
        saf.h(e);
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

    public static ka6 getFragment(Activity activity) {
        return getFragment(new fa6(activity));
    }

    public static ka6 getFragment(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
