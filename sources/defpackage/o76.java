package defpackage;

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
public abstract class o76 {
    protected final s76 mLifecycleFragment;

    public o76(s76 s76Var) {
        this.mLifecycleFragment = s76Var;
    }

    public static s76 getFragment(n76 n76Var) {
        qhd qhdVar;
        q0e q0eVar;
        Activity activity = n76Var.a;
        if (activity instanceof ns4) {
            ns4 ns4Var = (ns4) activity;
            WeakHashMap weakHashMap = q0e.m0;
            qt4 t = ns4Var.t();
            WeakHashMap weakHashMap2 = q0e.m0;
            WeakReference weakReference = (WeakReference) weakHashMap2.get(ns4Var);
            if (weakReference != null && (q0eVar = (q0e) weakReference.get()) != null) {
                return q0eVar;
            }
            try {
                q0e q0eVar2 = (q0e) t.D("SLifecycleFragmentImpl");
                if (q0eVar2 == null || q0eVar2.x) {
                    q0eVar2 = new q0e();
                    ne0 ne0Var = new ne0(t);
                    ne0Var.f(0, q0eVar2, "SLifecycleFragmentImpl");
                    ne0Var.e(true, true);
                }
                weakHashMap2.put(ns4Var, new WeakReference(q0eVar2));
                return q0eVar2;
            } catch (ClassCastException e) {
                du3.e("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e);
                return null;
            }
        }
        WeakHashMap weakHashMap3 = qhd.b;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(activity);
        if (weakReference2 != null && (qhdVar = (qhd) weakReference2.get()) != null) {
            return qhdVar;
        }
        try {
            qhd qhdVar2 = (qhd) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
            if (qhdVar2 == null || qhdVar2.isRemoving()) {
                qhdVar2 = new qhd();
                activity.getFragmentManager().beginTransaction().add(qhdVar2, "LifecycleFragmentImpl").commitAllowingStateLoss();
            }
            weakHashMap3.put(activity, new WeakReference(qhdVar2));
            return qhdVar2;
        } catch (ClassCastException e2) {
            du3.e("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e2);
            return null;
        }
    }

    public Activity getActivity() {
        Activity e = this.mLifecycleFragment.e();
        r4f.h(e);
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

    public static s76 getFragment(Activity activity) {
        return getFragment(new n76(activity));
    }

    public static s76 getFragment(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
