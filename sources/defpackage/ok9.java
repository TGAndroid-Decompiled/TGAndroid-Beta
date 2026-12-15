package defpackage;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
public class ok9 extends Fragment {
    public static final int b = 0;
    public hx8 a;

    public static final class a implements Application.ActivityLifecycleCallbacks {
        public static final nk9 Companion = new Object();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            nk9.a(activity);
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
            int i = ok9.b;
            mk9.a(activity, l96.ON_CREATE);
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            int i = ok9.b;
            mk9.a(activity, l96.ON_RESUME);
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            int i = ok9.b;
            mk9.a(activity, l96.ON_START);
        }

        @Override
        public void onActivityPreDestroyed(Activity activity) {
            activity.getClass();
            int i = ok9.b;
            mk9.a(activity, l96.ON_DESTROY);
        }

        @Override
        public void onActivityPrePaused(Activity activity) {
            activity.getClass();
            int i = ok9.b;
            mk9.a(activity, l96.ON_PAUSE);
        }

        @Override
        public void onActivityPreStopped(Activity activity) {
            activity.getClass();
            int i = ok9.b;
            mk9.a(activity, l96.ON_STOP);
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

    public final void a(l96 l96Var) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            activity.getClass();
            mk9.a(activity, l96Var);
        }
    }

    @Override
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(l96.ON_CREATE);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        a(l96.ON_DESTROY);
        this.a = null;
    }

    @Override
    public final void onPause() {
        super.onPause();
        a(l96.ON_PAUSE);
    }

    @Override
    public final void onResume() {
        super.onResume();
        hx8 hx8Var = this.a;
        if (hx8Var != null) {
            ((ix8) hx8Var.b).a();
        }
        a(l96.ON_RESUME);
    }

    @Override
    public final void onStart() {
        super.onStart();
        hx8 hx8Var = this.a;
        if (hx8Var != null) {
            ix8 ix8Var = (ix8) hx8Var.b;
            int i = ix8Var.a + 1;
            ix8Var.a = i;
            if (i == 1 && ix8Var.d) {
                ix8Var.f.e(l96.ON_START);
                ix8Var.d = false;
            }
        }
        a(l96.ON_START);
    }

    @Override
    public final void onStop() {
        super.onStop();
        a(l96.ON_STOP);
    }
}
