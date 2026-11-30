package defpackage;

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
public abstract class e46 {
    protected final i46 mLifecycleFragment;

    public e46(i46 i46Var) {
        this.mLifecycleFragment = i46Var;
    }

    public static i46 getFragment(d46 d46Var) {
        acd acdVar;
        avd avdVar;
        Activity activity = d46Var.a;
        if (activity instanceof hq4) {
            hq4 hq4Var = (hq4) activity;
            WeakHashMap weakHashMap = avd.m0;
            ir4 u = hq4Var.u();
            WeakHashMap weakHashMap2 = avd.m0;
            WeakReference weakReference = (WeakReference) weakHashMap2.get(hq4Var);
            if (weakReference != null && (avdVar = (avd) weakReference.get()) != null) {
                return avdVar;
            }
            try {
                avd avdVar2 = (avd) u.D("SLifecycleFragmentImpl");
                if (avdVar2 == null || avdVar2.x) {
                    avdVar2 = new avd();
                    kd0 kd0Var = new kd0(u);
                    kd0Var.f(0, avdVar2, "SLifecycleFragmentImpl");
                    kd0Var.e(true, true);
                }
                weakHashMap2.put(hq4Var, new WeakReference(avdVar2));
                return avdVar2;
            } catch (ClassCastException e) {
                bv3.f("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e);
                return null;
            }
        }
        WeakHashMap weakHashMap3 = acd.b;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(activity);
        if (weakReference2 != null && (acdVar = (acd) weakReference2.get()) != null) {
            return acdVar;
        }
        try {
            acd acdVar2 = (acd) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
            if (acdVar2 == null || acdVar2.isRemoving()) {
                acdVar2 = new acd();
                activity.getFragmentManager().beginTransaction().add(acdVar2, "LifecycleFragmentImpl").commitAllowingStateLoss();
            }
            weakHashMap3.put(activity, new WeakReference(acdVar2));
            return acdVar2;
        } catch (ClassCastException e2) {
            bv3.f("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e2);
            return null;
        }
    }

    public Activity getActivity() {
        Activity e = this.mLifecycleFragment.e();
        vye.h(e);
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

    public static i46 getFragment(Activity activity) {
        return getFragment(new d46(activity));
    }

    public static i46 getFragment(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
