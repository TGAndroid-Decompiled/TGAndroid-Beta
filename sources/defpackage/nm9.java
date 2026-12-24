package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Build;
import defpackage.pm9;
public abstract class nm9 {
    public static void a(Activity activity, ca6 ca6Var) {
        ca6Var.getClass();
        if (activity instanceof ma6) {
            oa6 m = ((ma6) activity).m();
            if (vu8.B(m)) {
                m.e(ca6Var);
            }
        }
    }

    public static void b(Activity activity) {
        if (Build.VERSION.SDK_INT >= 29) {
            pm9.a.Companion.getClass();
            om9.a(activity);
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new Fragment(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}
