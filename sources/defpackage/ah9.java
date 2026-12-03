package defpackage;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
public class ah9 extends Fragment {
    public static final int b = 0;
    public xt8 a;

    public static final class a implements Application.ActivityLifecycleCallbacks {
        public static final zg9 Companion = new Object();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            zg9.a(activity);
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
            int i = ah9.b;
            yg9.a(activity, u66.ON_CREATE);
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            int i = ah9.b;
            yg9.a(activity, u66.ON_RESUME);
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            int i = ah9.b;
            yg9.a(activity, u66.ON_START);
        }

        @Override
        public void onActivityPreDestroyed(Activity activity) {
            activity.getClass();
            int i = ah9.b;
            yg9.a(activity, u66.ON_DESTROY);
        }

        @Override
        public void onActivityPrePaused(Activity activity) {
            activity.getClass();
            int i = ah9.b;
            yg9.a(activity, u66.ON_PAUSE);
        }

        @Override
        public void onActivityPreStopped(Activity activity) {
            activity.getClass();
            int i = ah9.b;
            yg9.a(activity, u66.ON_STOP);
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

    public final void a(u66 u66Var) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            activity.getClass();
            yg9.a(activity, u66Var);
        }
    }

    @Override
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(u66.ON_CREATE);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        a(u66.ON_DESTROY);
        this.a = null;
    }

    @Override
    public final void onPause() {
        super.onPause();
        a(u66.ON_PAUSE);
    }

    @Override
    public final void onResume() {
        super.onResume();
        xt8 xt8Var = this.a;
        if (xt8Var != null) {
            ((yt8) xt8Var.b).a();
        }
        a(u66.ON_RESUME);
    }

    @Override
    public final void onStart() {
        super.onStart();
        xt8 xt8Var = this.a;
        if (xt8Var != null) {
            yt8 yt8Var = (yt8) xt8Var.b;
            int i = yt8Var.a + 1;
            yt8Var.a = i;
            if (i == 1 && yt8Var.d) {
                yt8Var.f.e(u66.ON_START);
                yt8Var.d = false;
            }
        }
        a(u66.ON_START);
    }

    @Override
    public final void onStop() {
        super.onStop();
        a(u66.ON_STOP);
    }
}
