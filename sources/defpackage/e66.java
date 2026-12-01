package defpackage;

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
public abstract class e66 {
    protected final i66 mLifecycleFragment;

    public e66(i66 i66Var) {
        this.mLifecycleFragment = i66Var;
    }

    public static i66 getFragment(d66 d66Var) {
        sed sedVar;
        txd txdVar;
        Activity activity = d66Var.a;
        if (activity instanceof ir4) {
            ir4 ir4Var = (ir4) activity;
            WeakHashMap weakHashMap = txd.m0;
            js4 u = ir4Var.u();
            WeakHashMap weakHashMap2 = txd.m0;
            WeakReference weakReference = (WeakReference) weakHashMap2.get(ir4Var);
            if (weakReference != null && (txdVar = (txd) weakReference.get()) != null) {
                return txdVar;
            }
            try {
                txd txdVar2 = (txd) u.D("SLifecycleFragmentImpl");
                if (txdVar2 == null || txdVar2.x) {
                    txdVar2 = new txd();
                    ud0 ud0Var = new ud0(u);
                    ud0Var.f(0, txdVar2, "SLifecycleFragmentImpl");
                    ud0Var.e(true, true);
                }
                weakHashMap2.put(ir4Var, new WeakReference(txdVar2));
                return txdVar2;
            } catch (ClassCastException e) {
                dt3.f("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e);
                return null;
            }
        }
        WeakHashMap weakHashMap3 = sed.b;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(activity);
        if (weakReference2 != null && (sedVar = (sed) weakReference2.get()) != null) {
            return sedVar;
        }
        try {
            sed sedVar2 = (sed) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
            if (sedVar2 == null || sedVar2.isRemoving()) {
                sedVar2 = new sed();
                activity.getFragmentManager().beginTransaction().add(sedVar2, "LifecycleFragmentImpl").commitAllowingStateLoss();
            }
            weakHashMap3.put(activity, new WeakReference(sedVar2));
            return sedVar2;
        } catch (ClassCastException e2) {
            dt3.f("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e2);
            return null;
        }
    }

    public Activity getActivity() {
        Activity e = this.mLifecycleFragment.e();
        t1f.h(e);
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

    public static i66 getFragment(Activity activity) {
        return getFragment(new d66(activity));
    }

    public static i66 getFragment(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
