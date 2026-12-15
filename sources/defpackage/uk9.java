package defpackage;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
public class uk9 extends Fragment {
    public static final int b = 0;
    public nx8 a;

    public static final class a implements Application.ActivityLifecycleCallbacks {
        public static final tk9 Companion = new Object();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            tk9.a(activity);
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
            int i = uk9.b;
            sk9.a(activity, q96.ON_CREATE);
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            int i = uk9.b;
            sk9.a(activity, q96.ON_RESUME);
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            int i = uk9.b;
            sk9.a(activity, q96.ON_START);
        }

        @Override
        public void onActivityPreDestroyed(Activity activity) {
            activity.getClass();
            int i = uk9.b;
            sk9.a(activity, q96.ON_DESTROY);
        }

        @Override
        public void onActivityPrePaused(Activity activity) {
            activity.getClass();
            int i = uk9.b;
            sk9.a(activity, q96.ON_PAUSE);
        }

        @Override
        public void onActivityPreStopped(Activity activity) {
            activity.getClass();
            int i = uk9.b;
            sk9.a(activity, q96.ON_STOP);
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

    public final void a(q96 q96Var) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            activity.getClass();
            sk9.a(activity, q96Var);
        }
    }

    @Override
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(q96.ON_CREATE);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        a(q96.ON_DESTROY);
        this.a = null;
    }

    @Override
    public final void onPause() {
        super.onPause();
        a(q96.ON_PAUSE);
    }

    @Override
    public final void onResume() {
        super.onResume();
        nx8 nx8Var = this.a;
        if (nx8Var != null) {
            ((ox8) nx8Var.b).a();
        }
        a(q96.ON_RESUME);
    }

    @Override
    public final void onStart() {
        super.onStart();
        nx8 nx8Var = this.a;
        if (nx8Var != null) {
            ox8 ox8Var = (ox8) nx8Var.b;
            int i = ox8Var.a + 1;
            ox8Var.a = i;
            if (i == 1 && ox8Var.d) {
                ox8Var.f.e(q96.ON_START);
                ox8Var.d = false;
            }
        }
        a(q96.ON_START);
    }

    @Override
    public final void onStop() {
        super.onStop();
        a(q96.ON_STOP);
    }
}
