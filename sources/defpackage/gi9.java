package defpackage;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
public class gi9 extends Fragment {
    public static final int b = 0;
    public vp8 a;

    public static final class a implements Application.ActivityLifecycleCallbacks {
        public static final fi9 Companion = new Object();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            fi9.a(activity);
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
            int i = gi9.b;
            ei9.a(activity, f76.ON_CREATE);
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            int i = gi9.b;
            ei9.a(activity, f76.ON_RESUME);
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            int i = gi9.b;
            ei9.a(activity, f76.ON_START);
        }

        @Override
        public void onActivityPreDestroyed(Activity activity) {
            activity.getClass();
            int i = gi9.b;
            ei9.a(activity, f76.ON_DESTROY);
        }

        @Override
        public void onActivityPrePaused(Activity activity) {
            activity.getClass();
            int i = gi9.b;
            ei9.a(activity, f76.ON_PAUSE);
        }

        @Override
        public void onActivityPreStopped(Activity activity) {
            activity.getClass();
            int i = gi9.b;
            ei9.a(activity, f76.ON_STOP);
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

    public final void a(f76 f76Var) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            activity.getClass();
            ei9.a(activity, f76Var);
        }
    }

    @Override
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(f76.ON_CREATE);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        a(f76.ON_DESTROY);
        this.a = null;
    }

    @Override
    public final void onPause() {
        super.onPause();
        a(f76.ON_PAUSE);
    }

    @Override
    public final void onResume() {
        super.onResume();
        vp8 vp8Var = this.a;
        if (vp8Var != null) {
            ((hv8) vp8Var.b).a();
        }
        a(f76.ON_RESUME);
    }

    @Override
    public final void onStart() {
        super.onStart();
        vp8 vp8Var = this.a;
        if (vp8Var != null) {
            hv8 hv8Var = (hv8) vp8Var.b;
            int i = hv8Var.a + 1;
            hv8Var.a = i;
            if (i == 1 && hv8Var.d) {
                hv8Var.f.e(f76.ON_START);
                hv8Var.d = false;
            }
        }
        a(f76.ON_START);
    }

    @Override
    public final void onStop() {
        super.onStop();
        a(f76.ON_STOP);
    }
}
