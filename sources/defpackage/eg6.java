package defpackage;

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
public abstract class eg6 {
    protected final ig6 mLifecycleFragment;

    public eg6(ig6 ig6Var) {
        this.mLifecycleFragment = ig6Var;
    }

    public static ig6 getFragment(dg6 dg6Var) {
        bwd bwdVar;
        vee veeVar;
        Activity activity = dg6Var.a;
        if (activity instanceof fy4) {
            fy4 fy4Var = (fy4) activity;
            WeakHashMap weakHashMap = vee.p0;
            gz4 s = fy4Var.s();
            WeakHashMap weakHashMap2 = vee.p0;
            WeakReference weakReference = (WeakReference) weakHashMap2.get(fy4Var);
            if (weakReference != null && (veeVar = (vee) weakReference.get()) != null) {
                return veeVar;
            }
            try {
                vee veeVar2 = (vee) s.D("SLifecycleFragmentImpl");
                if (veeVar2 == null || veeVar2.x) {
                    veeVar2 = new vee();
                    eg0 eg0Var = new eg0(s);
                    eg0Var.f(0, veeVar2, "SLifecycleFragmentImpl");
                    eg0Var.e(true, true);
                }
                weakHashMap2.put(fy4Var, new WeakReference(veeVar2));
                return veeVar2;
            } catch (ClassCastException e) {
                fv3.f("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e);
                return null;
            }
        }
        WeakHashMap weakHashMap3 = bwd.b;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(activity);
        if (weakReference2 != null && (bwdVar = (bwd) weakReference2.get()) != null) {
            return bwdVar;
        }
        try {
            bwd bwdVar2 = (bwd) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
            if (bwdVar2 == null || bwdVar2.isRemoving()) {
                bwdVar2 = new bwd();
                activity.getFragmentManager().beginTransaction().add(bwdVar2, "LifecycleFragmentImpl").commitAllowingStateLoss();
            }
            weakHashMap3.put(activity, new WeakReference(bwdVar2));
            return bwdVar2;
        } catch (ClassCastException e2) {
            fv3.f("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e2);
            return null;
        }
    }

    public Activity getActivity() {
        Activity e = this.mLifecycleFragment.e();
        rjf.h(e);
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

    public static ig6 getFragment(Activity activity) {
        return getFragment(new dg6(activity));
    }

    public static ig6 getFragment(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
