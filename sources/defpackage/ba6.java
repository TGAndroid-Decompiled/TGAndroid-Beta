package defpackage;

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
public abstract class ba6 {
    protected final fa6 mLifecycleFragment;

    public ba6(fa6 fa6Var) {
        this.mLifecycleFragment = fa6Var;
    }

    public static fa6 getFragment(aa6 aa6Var) {
        sag sagVar;
        mtg mtgVar;
        Activity activity = aa6Var.a;
        if (activity instanceof du4) {
            du4 du4Var = (du4) activity;
            WeakHashMap weakHashMap = mtg.p0;
            dv4 s = du4Var.s();
            WeakHashMap weakHashMap2 = mtg.p0;
            WeakReference weakReference = (WeakReference) weakHashMap2.get(du4Var);
            if (weakReference != null && (mtgVar = (mtg) weakReference.get()) != null) {
                return mtgVar;
            }
            try {
                mtg mtgVar2 = (mtg) s.D("SLifecycleFragmentImpl");
                if (mtgVar2 == null || mtgVar2.x) {
                    mtgVar2 = new mtg();
                    jf0 jf0Var = new jf0(s);
                    jf0Var.f(0, mtgVar2, "SLifecycleFragmentImpl");
                    jf0Var.e(true, true);
                }
                weakHashMap2.put(du4Var, new WeakReference(mtgVar2));
                return mtgVar2;
            } catch (ClassCastException e) {
                bs3.e("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e);
                return null;
            }
        }
        WeakHashMap weakHashMap3 = sag.b;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(activity);
        if (weakReference2 != null && (sagVar = (sag) weakReference2.get()) != null) {
            return sagVar;
        }
        try {
            sag sagVar2 = (sag) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
            if (sagVar2 == null || sagVar2.isRemoving()) {
                sagVar2 = new sag();
                activity.getFragmentManager().beginTransaction().add(sagVar2, "LifecycleFragmentImpl").commitAllowingStateLoss();
            }
            weakHashMap3.put(activity, new WeakReference(sagVar2));
            return sagVar2;
        } catch (ClassCastException e2) {
            bs3.e("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e2);
            return null;
        }
    }

    public Activity getActivity() {
        Activity e = this.mLifecycleFragment.e();
        ryh.h(e);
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

    public static fa6 getFragment(Activity activity) {
        return getFragment(new aa6(activity));
    }

    public static fa6 getFragment(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
