package defpackage;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
public class pm9 extends Fragment {
    public static final int b = 0;
    public pr4 a;

    public static final class a implements Application.ActivityLifecycleCallbacks {
        public static final om9 Companion = new Object();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            om9.a(activity);
        }

        @Override
        public void onActivityCreated(Activity activity, Bundle bundle) {
            activity.getClass();
        }

        @Override
        public void onActivityDestroyed(Activity activity) {
            activity.getClass();
        }

        @Override
        public void onActivityPaused(Activity activity) {
            activity.getClass();
        }

        @Override
        public void onActivityPostCreated(Activity activity, Bundle bundle) {
            activity.getClass();
            int i = pm9.b;
            nm9.a(activity, ca6.ON_CREATE);
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            int i = pm9.b;
            nm9.a(activity, ca6.ON_RESUME);
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            int i = pm9.b;
            nm9.a(activity, ca6.ON_START);
        }

        @Override
        public void onActivityPreDestroyed(Activity activity) {
            activity.getClass();
            int i = pm9.b;
            nm9.a(activity, ca6.ON_DESTROY);
        }

        @Override
        public void onActivityPrePaused(Activity activity) {
            activity.getClass();
            int i = pm9.b;
            nm9.a(activity, ca6.ON_PAUSE);
        }

        @Override
        public void onActivityPreStopped(Activity activity) {
            activity.getClass();
            int i = pm9.b;
            nm9.a(activity, ca6.ON_STOP);
        }

        @Override
        public void onActivityResumed(Activity activity) {
            activity.getClass();
        }

        @Override
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            activity.getClass();
            bundle.getClass();
        }

        @Override
        public void onActivityStarted(Activity activity) {
            activity.getClass();
        }

        @Override
        public void onActivityStopped(Activity activity) {
            activity.getClass();
        }
    }

    public final void a(ca6 ca6Var) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            activity.getClass();
            nm9.a(activity, ca6Var);
        }
    }

    @Override
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(ca6.ON_CREATE);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        a(ca6.ON_DESTROY);
        this.a = null;
    }

    @Override
    public final void onPause() {
        super.onPause();
        a(ca6.ON_PAUSE);
    }

    @Override
    public final void onResume() {
        super.onResume();
        pr4 pr4Var = this.a;
        if (pr4Var != null) {
            ((dz8) pr4Var.b).a();
        }
        a(ca6.ON_RESUME);
    }

    @Override
    public final void onStart() {
        super.onStart();
        pr4 pr4Var = this.a;
        if (pr4Var != null) {
            dz8 dz8Var = (dz8) pr4Var.b;
            int i = dz8Var.a + 1;
            dz8Var.a = i;
            if (i == 1 && dz8Var.d) {
                dz8Var.f.e(ca6.ON_START);
                dz8Var.d = false;
            }
        }
        a(ca6.ON_START);
    }

    @Override
    public final void onStop() {
        super.onStop();
        a(ca6.ON_STOP);
    }
}
