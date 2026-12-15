package defpackage;

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
public abstract class u96 {
    protected final y96 mLifecycleFragment;

    public u96(y96 y96Var) {
        this.mLifecycleFragment = y96Var;
    }

    public static y96 getFragment(t96 t96Var) {
        ikd ikdVar;
        i3e i3eVar;
        Activity activity = t96Var.a;
        if (activity instanceof ht4) {
            ht4 ht4Var = (ht4) activity;
            WeakHashMap weakHashMap = i3e.m0;
            ju4 t = ht4Var.t();
            WeakHashMap weakHashMap2 = i3e.m0;
            WeakReference weakReference = (WeakReference) weakHashMap2.get(ht4Var);
            if (weakReference != null && (i3eVar = (i3e) weakReference.get()) != null) {
                return i3eVar;
            }
            try {
                i3e i3eVar2 = (i3e) t.D("SLifecycleFragmentImpl");
                if (i3eVar2 == null || i3eVar2.x) {
                    i3eVar2 = new i3e();
                    te0 te0Var = new te0(t);
                    te0Var.f(0, i3eVar2, "SLifecycleFragmentImpl");
                    te0Var.e(true, true);
                }
                weakHashMap2.put(ht4Var, new WeakReference(i3eVar2));
                return i3eVar2;
            } catch (ClassCastException e) {
                wu3.f("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e);
                return null;
            }
        }
        WeakHashMap weakHashMap3 = ikd.b;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(activity);
        if (weakReference2 != null && (ikdVar = (ikd) weakReference2.get()) != null) {
            return ikdVar;
        }
        try {
            ikd ikdVar2 = (ikd) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
            if (ikdVar2 == null || ikdVar2.isRemoving()) {
                ikdVar2 = new ikd();
                activity.getFragmentManager().beginTransaction().add(ikdVar2, "LifecycleFragmentImpl").commitAllowingStateLoss();
            }
            weakHashMap3.put(activity, new WeakReference(ikdVar2));
            return ikdVar2;
        } catch (ClassCastException e2) {
            wu3.f("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e2);
            return null;
        }
    }

    public Activity getActivity() {
        Activity e = this.mLifecycleFragment.e();
        n7f.h(e);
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

    public static y96 getFragment(Activity activity) {
        return getFragment(new t96(activity));
    }

    public static y96 getFragment(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
