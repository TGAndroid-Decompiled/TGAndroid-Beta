package defpackage;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
public class sk9 extends Fragment {
    public static final int b = 0;
    public lx8 a;

    public static final class a implements Application.ActivityLifecycleCallbacks {
        public static final rk9 Companion = new Object();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            rk9.a(activity);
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
            int i = sk9.b;
            qk9.a(activity, o96.ON_CREATE);
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            int i = sk9.b;
            qk9.a(activity, o96.ON_RESUME);
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            int i = sk9.b;
            qk9.a(activity, o96.ON_START);
        }

        @Override
        public void onActivityPreDestroyed(Activity activity) {
            activity.getClass();
            int i = sk9.b;
            qk9.a(activity, o96.ON_DESTROY);
        }

        @Override
        public void onActivityPrePaused(Activity activity) {
            activity.getClass();
            int i = sk9.b;
            qk9.a(activity, o96.ON_PAUSE);
        }

        @Override
        public void onActivityPreStopped(Activity activity) {
            activity.getClass();
            int i = sk9.b;
            qk9.a(activity, o96.ON_STOP);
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

    public final void a(o96 o96Var) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            activity.getClass();
            qk9.a(activity, o96Var);
        }
    }

    @Override
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(o96.ON_CREATE);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        a(o96.ON_DESTROY);
        this.a = null;
    }

    @Override
    public final void onPause() {
        super.onPause();
        a(o96.ON_PAUSE);
    }

    @Override
    public final void onResume() {
        super.onResume();
        lx8 lx8Var = this.a;
        if (lx8Var != null) {
            ((mx8) lx8Var.b).a();
        }
        a(o96.ON_RESUME);
    }

    @Override
    public final void onStart() {
        super.onStart();
        lx8 lx8Var = this.a;
        if (lx8Var != null) {
            mx8 mx8Var = (mx8) lx8Var.b;
            int i = mx8Var.a + 1;
            mx8Var.a = i;
            if (i == 1 && mx8Var.d) {
                mx8Var.f.e(o96.ON_START);
                mx8Var.d = false;
            }
        }
        a(o96.ON_START);
    }

    @Override
    public final void onStop() {
        super.onStop();
        a(o96.ON_STOP);
    }
}
