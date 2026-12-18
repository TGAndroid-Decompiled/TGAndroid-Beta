package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Build;
import defpackage.rr9;
public abstract class pr9 {
    public static void a(Activity activity, ue6 ue6Var) {
        ue6Var.getClass();
        if (activity instanceof ef6) {
            gf6 m = ((ef6) activity).m();
            if (wz8.B(m)) {
                m.e(ue6Var);
            }
        }
    }

    public static void b(Activity activity) {
        if (Build.VERSION.SDK_INT >= 29) {
            rr9.a.Companion.getClass();
            qr9.a(activity);
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new Fragment(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}
