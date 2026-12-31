package defpackage;

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
public abstract class q66 {
    protected final u66 mLifecycleFragment;

    public q66(u66 u66Var) {
        this.mLifecycleFragment = u66Var;
    }

    public static u66 getFragment(p66 p66Var) {
        hig higVar;
        a1h a1hVar;
        Activity activity = p66Var.a;
        if (activity instanceof pr4) {
            pr4 pr4Var = (pr4) activity;
            WeakHashMap weakHashMap = a1h.p0;
            ps4 s = pr4Var.s();
            WeakHashMap weakHashMap2 = a1h.p0;
            WeakReference weakReference = (WeakReference) weakHashMap2.get(pr4Var);
            if (weakReference != null && (a1hVar = (a1h) weakReference.get()) != null) {
                return a1hVar;
            }
            try {
                a1h a1hVar2 = (a1h) s.D("SLifecycleFragmentImpl");
                if (a1hVar2 == null || a1hVar2.x) {
                    a1hVar2 = new a1h();
                    df0 df0Var = new df0(s);
                    df0Var.f(0, a1hVar2, "SLifecycleFragmentImpl");
                    df0Var.e(true, true);
                }
                weakHashMap2.put(pr4Var, new WeakReference(a1hVar2));
                return a1hVar2;
            } catch (ClassCastException e) {
                lq3.e("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e);
                return null;
            }
        }
        WeakHashMap weakHashMap3 = hig.b;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(activity);
        if (weakReference2 != null && (higVar = (hig) weakReference2.get()) != null) {
            return higVar;
        }
        try {
            hig higVar2 = (hig) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
            if (higVar2 == null || higVar2.isRemoving()) {
                higVar2 = new hig();
                activity.getFragmentManager().beginTransaction().add(higVar2, "LifecycleFragmentImpl").commitAllowingStateLoss();
            }
            weakHashMap3.put(activity, new WeakReference(higVar2));
            return higVar2;
        } catch (ClassCastException e2) {
            lq3.e("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e2);
            return null;
        }
    }

    public Activity getActivity() {
        Activity e = this.mLifecycleFragment.e();
        z6i.h(e);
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

    public static u66 getFragment(Activity activity) {
        return getFragment(new p66(activity));
    }

    public static u66 getFragment(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
