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
        wed wedVar;
        xxd xxdVar;
        Activity activity = d66Var.a;
        if (activity instanceof ir4) {
            ir4 ir4Var = (ir4) activity;
            WeakHashMap weakHashMap = xxd.m0;
            js4 u = ir4Var.u();
            WeakHashMap weakHashMap2 = xxd.m0;
            WeakReference weakReference = (WeakReference) weakHashMap2.get(ir4Var);
            if (weakReference != null && (xxdVar = (xxd) weakReference.get()) != null) {
                return xxdVar;
            }
            try {
                xxd xxdVar2 = (xxd) u.D("SLifecycleFragmentImpl");
                if (xxdVar2 == null || xxdVar2.x) {
                    xxdVar2 = new xxd();
                    ud0 ud0Var = new ud0(u);
                    ud0Var.f(0, xxdVar2, "SLifecycleFragmentImpl");
                    ud0Var.e(true, true);
                }
                weakHashMap2.put(ir4Var, new WeakReference(xxdVar2));
                return xxdVar2;
            } catch (ClassCastException e) {
                dt3.f("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e);
                return null;
            }
        }
        WeakHashMap weakHashMap3 = wed.b;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(activity);
        if (weakReference2 != null && (wedVar = (wed) weakReference2.get()) != null) {
            return wedVar;
        }
        try {
            wed wedVar2 = (wed) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
            if (wedVar2 == null || wedVar2.isRemoving()) {
                wedVar2 = new wed();
                activity.getFragmentManager().beginTransaction().add(wedVar2, "LifecycleFragmentImpl").commitAllowingStateLoss();
            }
            weakHashMap3.put(activity, new WeakReference(wedVar2));
            return wedVar2;
        } catch (ClassCastException e2) {
            dt3.f("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e2);
            return null;
        }
    }

    public Activity getActivity() {
        Activity e = this.mLifecycleFragment.e();
        x1f.h(e);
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
