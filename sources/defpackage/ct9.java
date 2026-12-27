package defpackage;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
public class ct9 extends Fragment {
    public static final int b = 0;
    public qs8 a;

    public static final class a implements Application.ActivityLifecycleCallbacks {
        public static final bt9 Companion = new Object();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            bt9.a(activity);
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
            int i = ct9.b;
            at9.a(activity, vf6.ON_CREATE);
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            int i = ct9.b;
            at9.a(activity, vf6.ON_RESUME);
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            int i = ct9.b;
            at9.a(activity, vf6.ON_START);
        }

        @Override
        public void onActivityPreDestroyed(Activity activity) {
            activity.getClass();
            int i = ct9.b;
            at9.a(activity, vf6.ON_DESTROY);
        }

        @Override
        public void onActivityPrePaused(Activity activity) {
            activity.getClass();
            int i = ct9.b;
            at9.a(activity, vf6.ON_PAUSE);
        }

        @Override
        public void onActivityPreStopped(Activity activity) {
            activity.getClass();
            int i = ct9.b;
            at9.a(activity, vf6.ON_STOP);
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

    public final void a(vf6 vf6Var) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            activity.getClass();
            at9.a(activity, vf6Var);
        }
    }

    @Override
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(vf6.ON_CREATE);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        a(vf6.ON_DESTROY);
        this.a = null;
    }

    @Override
    public final void onPause() {
        super.onPause();
        a(vf6.ON_PAUSE);
    }

    @Override
    public final void onResume() {
        super.onResume();
        qs8 qs8Var = this.a;
        if (qs8Var != null) {
            ((q59) qs8Var.b).a();
        }
        a(vf6.ON_RESUME);
    }

    @Override
    public final void onStart() {
        super.onStart();
        qs8 qs8Var = this.a;
        if (qs8Var != null) {
            q59 q59Var = (q59) qs8Var.b;
            int i = q59Var.a + 1;
            q59Var.a = i;
            if (i == 1 && q59Var.d) {
                q59Var.f.e(vf6.ON_START);
                q59Var.d = false;
            }
        }
        a(vf6.ON_START);
    }

    @Override
    public final void onStop() {
        super.onStop();
        a(vf6.ON_STOP);
    }
}
