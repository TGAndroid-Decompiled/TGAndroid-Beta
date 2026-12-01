package defpackage;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
public class ig9 extends Fragment {
    public static final int b = 0;
    public li4 a;

    public static final class a implements Application.ActivityLifecycleCallbacks {
        public static final hg9 Companion = new Object();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            hg9.a(activity);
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
            int i = ig9.b;
            gg9.a(activity, a66.ON_CREATE);
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            int i = ig9.b;
            gg9.a(activity, a66.ON_RESUME);
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            int i = ig9.b;
            gg9.a(activity, a66.ON_START);
        }

        @Override
        public void onActivityPreDestroyed(Activity activity) {
            activity.getClass();
            int i = ig9.b;
            gg9.a(activity, a66.ON_DESTROY);
        }

        @Override
        public void onActivityPrePaused(Activity activity) {
            activity.getClass();
            int i = ig9.b;
            gg9.a(activity, a66.ON_PAUSE);
        }

        @Override
        public void onActivityPreStopped(Activity activity) {
            activity.getClass();
            int i = ig9.b;
            gg9.a(activity, a66.ON_STOP);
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

    public final void a(a66 a66Var) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            activity.getClass();
            gg9.a(activity, a66Var);
        }
    }

    @Override
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(a66.ON_CREATE);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        a(a66.ON_DESTROY);
        this.a = null;
    }

    @Override
    public final void onPause() {
        super.onPause();
        a(a66.ON_PAUSE);
    }

    @Override
    public final void onResume() {
        super.onResume();
        li4 li4Var = this.a;
        if (li4Var != null) {
            ((ft8) li4Var.b).a();
        }
        a(a66.ON_RESUME);
    }

    @Override
    public final void onStart() {
        super.onStart();
        li4 li4Var = this.a;
        if (li4Var != null) {
            ft8 ft8Var = (ft8) li4Var.b;
            int i = ft8Var.a + 1;
            ft8Var.a = i;
            if (i == 1 && ft8Var.d) {
                ft8Var.f.e(a66.ON_START);
                ft8Var.d = false;
            }
        }
        a(a66.ON_START);
    }

    @Override
    public final void onStop() {
        super.onStop();
        a(a66.ON_STOP);
    }
}
