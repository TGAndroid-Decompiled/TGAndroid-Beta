package defpackage;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
public class eg9 extends Fragment {
    public static final int b = 0;
    public ej4 a;

    public static final class a implements Application.ActivityLifecycleCallbacks {
        public static final dg9 Companion = new Object();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            dg9.a(activity);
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
            int i = eg9.b;
            cg9.a(activity, m66.ON_CREATE);
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            int i = eg9.b;
            cg9.a(activity, m66.ON_RESUME);
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            int i = eg9.b;
            cg9.a(activity, m66.ON_START);
        }

        @Override
        public void onActivityPreDestroyed(Activity activity) {
            activity.getClass();
            int i = eg9.b;
            cg9.a(activity, m66.ON_DESTROY);
        }

        @Override
        public void onActivityPrePaused(Activity activity) {
            activity.getClass();
            int i = eg9.b;
            cg9.a(activity, m66.ON_PAUSE);
        }

        @Override
        public void onActivityPreStopped(Activity activity) {
            activity.getClass();
            int i = eg9.b;
            cg9.a(activity, m66.ON_STOP);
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

    public final void a(m66 m66Var) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            activity.getClass();
            cg9.a(activity, m66Var);
        }
    }

    @Override
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(m66.ON_CREATE);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        a(m66.ON_DESTROY);
        this.a = null;
    }

    @Override
    public final void onPause() {
        super.onPause();
        a(m66.ON_PAUSE);
    }

    @Override
    public final void onResume() {
        super.onResume();
        ej4 ej4Var = this.a;
        if (ej4Var != null) {
            ((tt8) ej4Var.b).a();
        }
        a(m66.ON_RESUME);
    }

    @Override
    public final void onStart() {
        super.onStart();
        ej4 ej4Var = this.a;
        if (ej4Var != null) {
            tt8 tt8Var = (tt8) ej4Var.b;
            int i = tt8Var.a + 1;
            tt8Var.a = i;
            if (i == 1 && tt8Var.d) {
                tt8Var.f.e(m66.ON_START);
                tt8Var.d = false;
            }
        }
        a(m66.ON_START);
    }

    @Override
    public final void onStop() {
        super.onStop();
        a(m66.ON_STOP);
    }
}
