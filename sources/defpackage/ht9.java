package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Build;
import defpackage.jt9;
public abstract class ht9 {
    public static void a(Activity activity, dg6 dg6Var) {
        dg6Var.getClass();
        if (activity instanceof ng6) {
            pg6 m = ((ng6) activity).m();
            if (j19.B(m)) {
                m.e(dg6Var);
            }
        }
    }

    public static void b(Activity activity) {
        if (Build.VERSION.SDK_INT >= 29) {
            jt9.a.Companion.getClass();
            it9.a(activity);
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new Fragment(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}
