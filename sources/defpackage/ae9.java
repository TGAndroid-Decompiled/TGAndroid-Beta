package defpackage;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
public class ae9 extends Fragment {
    public static final int b = 0;
    public ui4 a;

    public static final class a implements Application.ActivityLifecycleCallbacks {
        public static final zd9 Companion = new Object();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            zd9.a(activity);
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
            int i = ae9.b;
            yd9.a(activity, a46.ON_CREATE);
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            int i = ae9.b;
            yd9.a(activity, a46.ON_RESUME);
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            int i = ae9.b;
            yd9.a(activity, a46.ON_START);
        }

        @Override
        public void onActivityPreDestroyed(Activity activity) {
            activity.getClass();
            int i = ae9.b;
            yd9.a(activity, a46.ON_DESTROY);
        }

        @Override
        public void onActivityPrePaused(Activity activity) {
            activity.getClass();
            int i = ae9.b;
            yd9.a(activity, a46.ON_PAUSE);
        }

        @Override
        public void onActivityPreStopped(Activity activity) {
            activity.getClass();
            int i = ae9.b;
            yd9.a(activity, a46.ON_STOP);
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

    public final void a(a46 a46Var) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            activity.getClass();
            yd9.a(activity, a46Var);
        }
    }

    @Override
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(a46.ON_CREATE);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        a(a46.ON_DESTROY);
        this.a = null;
    }

    @Override
    public final void onPause() {
        super.onPause();
        a(a46.ON_PAUSE);
    }

    @Override
    public final void onResume() {
        super.onResume();
        ui4 ui4Var = this.a;
        if (ui4Var != null) {
            ((wq8) ui4Var.b).a();
        }
        a(a46.ON_RESUME);
    }

    @Override
    public final void onStart() {
        super.onStart();
        ui4 ui4Var = this.a;
        if (ui4Var != null) {
            wq8 wq8Var = (wq8) ui4Var.b;
            int i = wq8Var.a + 1;
            wq8Var.a = i;
            if (i == 1 && wq8Var.d) {
                wq8Var.f.e(a46.ON_START);
                wq8Var.d = false;
            }
        }
        a(a46.ON_START);
    }

    @Override
    public final void onStop() {
        super.onStop();
        a(a46.ON_STOP);
    }
}
