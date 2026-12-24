package defpackage;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
public class jt9 extends Fragment {
    public static final int b = 0;
    public zp8 a;

    public static final class a implements Application.ActivityLifecycleCallbacks {
        public static final it9 Companion = new Object();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            it9.a(activity);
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
            int i = jt9.b;
            ht9.a(activity, dg6.ON_CREATE);
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            int i = jt9.b;
            ht9.a(activity, dg6.ON_RESUME);
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            int i = jt9.b;
            ht9.a(activity, dg6.ON_START);
        }

        @Override
        public void onActivityPreDestroyed(Activity activity) {
            activity.getClass();
            int i = jt9.b;
            ht9.a(activity, dg6.ON_DESTROY);
        }

        @Override
        public void onActivityPrePaused(Activity activity) {
            activity.getClass();
            int i = jt9.b;
            ht9.a(activity, dg6.ON_PAUSE);
        }

        @Override
        public void onActivityPreStopped(Activity activity) {
            activity.getClass();
            int i = jt9.b;
            ht9.a(activity, dg6.ON_STOP);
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

    public final void a(dg6 dg6Var) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            activity.getClass();
            ht9.a(activity, dg6Var);
        }
    }

    @Override
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(dg6.ON_CREATE);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        a(dg6.ON_DESTROY);
        this.a = null;
    }

    @Override
    public final void onPause() {
        super.onPause();
        a(dg6.ON_PAUSE);
    }

    @Override
    public final void onResume() {
        super.onResume();
        zp8 zp8Var = this.a;
        if (zp8Var != null) {
            ((v59) zp8Var.b).a();
        }
        a(dg6.ON_RESUME);
    }

    @Override
    public final void onStart() {
        super.onStart();
        zp8 zp8Var = this.a;
        if (zp8Var != null) {
            v59 v59Var = (v59) zp8Var.b;
            int i = v59Var.a + 1;
            v59Var.a = i;
            if (i == 1 && v59Var.d) {
                v59Var.f.e(dg6.ON_START);
                v59Var.d = false;
            }
        }
        a(dg6.ON_START);
    }

    @Override
    public final void onStop() {
        super.onStop();
        a(dg6.ON_STOP);
    }
}
