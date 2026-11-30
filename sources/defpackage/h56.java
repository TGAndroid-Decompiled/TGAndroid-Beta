package defpackage;

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
public abstract class h56 {
    protected final l56 mLifecycleFragment;

    public h56(l56 l56Var) {
        this.mLifecycleFragment = l56Var;
    }

    public static l56 getFragment(g56 g56Var) {
        tdd tddVar;
        twd twdVar;
        Activity activity = g56Var.a;
        if (activity instanceof mq4) {
            mq4 mq4Var = (mq4) activity;
            WeakHashMap weakHashMap = twd.m0;
            nr4 u = mq4Var.u();
            WeakHashMap weakHashMap2 = twd.m0;
            WeakReference weakReference = (WeakReference) weakHashMap2.get(mq4Var);
            if (weakReference != null && (twdVar = (twd) weakReference.get()) != null) {
                return twdVar;
            }
            try {
                twd twdVar2 = (twd) u.D("SLifecycleFragmentImpl");
                if (twdVar2 == null || twdVar2.x) {
                    twdVar2 = new twd();
                    kd0 kd0Var = new kd0(u);
                    kd0Var.f(0, twdVar2, "SLifecycleFragmentImpl");
                    kd0Var.e(true, true);
                }
                weakHashMap2.put(mq4Var, new WeakReference(twdVar2));
                return twdVar2;
            } catch (ClassCastException e) {
                js3.f("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e);
                return null;
            }
        }
        WeakHashMap weakHashMap3 = tdd.b;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(activity);
        if (weakReference2 != null && (tddVar = (tdd) weakReference2.get()) != null) {
            return tddVar;
        }
        try {
            tdd tddVar2 = (tdd) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
            if (tddVar2 == null || tddVar2.isRemoving()) {
                tddVar2 = new tdd();
                activity.getFragmentManager().beginTransaction().add(tddVar2, "LifecycleFragmentImpl").commitAllowingStateLoss();
            }
            weakHashMap3.put(activity, new WeakReference(tddVar2));
            return tddVar2;
        } catch (ClassCastException e2) {
            js3.f("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e2);
            return null;
        }
    }

    public Activity getActivity() {
        Activity e = this.mLifecycleFragment.e();
        r0f.h(e);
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

    public static l56 getFragment(Activity activity) {
        return getFragment(new g56(activity));
    }

    public static l56 getFragment(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
