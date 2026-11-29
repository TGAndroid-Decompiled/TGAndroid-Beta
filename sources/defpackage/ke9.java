package defpackage;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
public class ke9 extends Fragment {
    public static final int b = 0;
    public dr8 a;

    public static final class a implements Application.ActivityLifecycleCallbacks {
        public static final je9 Companion = new Object();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            je9.a(activity);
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
            int i = ke9.b;
            ie9.a(activity, v46.ON_CREATE);
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            int i = ke9.b;
            ie9.a(activity, v46.ON_RESUME);
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            int i = ke9.b;
            ie9.a(activity, v46.ON_START);
        }

        @Override
        public void onActivityPreDestroyed(Activity activity) {
            activity.getClass();
            int i = ke9.b;
            ie9.a(activity, v46.ON_DESTROY);
        }

        @Override
        public void onActivityPrePaused(Activity activity) {
            activity.getClass();
            int i = ke9.b;
            ie9.a(activity, v46.ON_PAUSE);
        }

        @Override
        public void onActivityPreStopped(Activity activity) {
            activity.getClass();
            int i = ke9.b;
            ie9.a(activity, v46.ON_STOP);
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

    public final void a(v46 v46Var) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            activity.getClass();
            ie9.a(activity, v46Var);
        }
    }

    @Override
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(v46.ON_CREATE);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        a(v46.ON_DESTROY);
        this.a = null;
    }

    @Override
    public final void onPause() {
        super.onPause();
        a(v46.ON_PAUSE);
    }

    @Override
    public final void onResume() {
        super.onResume();
        dr8 dr8Var = this.a;
        if (dr8Var != null) {
            ((er8) dr8Var.b).a();
        }
        a(v46.ON_RESUME);
    }

    @Override
    public final void onStart() {
        super.onStart();
        dr8 dr8Var = this.a;
        if (dr8Var != null) {
            er8 er8Var = (er8) dr8Var.b;
            int i = er8Var.a + 1;
            er8Var.a = i;
            if (i == 1 && er8Var.d) {
                er8Var.f.e(v46.ON_START);
                er8Var.d = false;
            }
        }
        a(v46.ON_START);
    }

    @Override
    public final void onStop() {
        super.onStop();
        a(v46.ON_STOP);
    }
}
