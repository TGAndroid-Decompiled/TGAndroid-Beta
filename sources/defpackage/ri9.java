package defpackage;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
public class ri9 extends Fragment {
    public static final int b = 0;
    public kt4 a;

    public static final class a implements Application.ActivityLifecycleCallbacks {
        public static final qi9 Companion = new Object();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            qi9.a(activity);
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
            int i = ri9.b;
            pi9.a(activity, k76.ON_CREATE);
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            int i = ri9.b;
            pi9.a(activity, k76.ON_RESUME);
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            int i = ri9.b;
            pi9.a(activity, k76.ON_START);
        }

        @Override
        public void onActivityPreDestroyed(Activity activity) {
            activity.getClass();
            int i = ri9.b;
            pi9.a(activity, k76.ON_DESTROY);
        }

        @Override
        public void onActivityPrePaused(Activity activity) {
            activity.getClass();
            int i = ri9.b;
            pi9.a(activity, k76.ON_PAUSE);
        }

        @Override
        public void onActivityPreStopped(Activity activity) {
            activity.getClass();
            int i = ri9.b;
            pi9.a(activity, k76.ON_STOP);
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

    public final void a(k76 k76Var) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            activity.getClass();
            pi9.a(activity, k76Var);
        }
    }

    @Override
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(k76.ON_CREATE);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        a(k76.ON_DESTROY);
        this.a = null;
    }

    @Override
    public final void onPause() {
        super.onPause();
        a(k76.ON_PAUSE);
    }

    @Override
    public final void onResume() {
        super.onResume();
        kt4 kt4Var = this.a;
        if (kt4Var != null) {
            ((mv8) kt4Var.b).a();
        }
        a(k76.ON_RESUME);
    }

    @Override
    public final void onStart() {
        super.onStart();
        kt4 kt4Var = this.a;
        if (kt4Var != null) {
            mv8 mv8Var = (mv8) kt4Var.b;
            int i = mv8Var.a + 1;
            mv8Var.a = i;
            if (i == 1 && mv8Var.d) {
                mv8Var.f.e(k76.ON_START);
                mv8Var.d = false;
            }
        }
        a(k76.ON_START);
    }

    @Override
    public final void onStop() {
        super.onStop();
        a(k76.ON_STOP);
    }
}
