package defpackage;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
public class bh9 extends Fragment {
    public static final int b = 0;
    public yt8 a;

    public static final class a implements Application.ActivityLifecycleCallbacks {
        public static final ah9 Companion = new Object();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            ah9.a(activity);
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
            int i = bh9.b;
            zg9.a(activity, w66.ON_CREATE);
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            int i = bh9.b;
            zg9.a(activity, w66.ON_RESUME);
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            int i = bh9.b;
            zg9.a(activity, w66.ON_START);
        }

        @Override
        public void onActivityPreDestroyed(Activity activity) {
            activity.getClass();
            int i = bh9.b;
            zg9.a(activity, w66.ON_DESTROY);
        }

        @Override
        public void onActivityPrePaused(Activity activity) {
            activity.getClass();
            int i = bh9.b;
            zg9.a(activity, w66.ON_PAUSE);
        }

        @Override
        public void onActivityPreStopped(Activity activity) {
            activity.getClass();
            int i = bh9.b;
            zg9.a(activity, w66.ON_STOP);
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

    public final void a(w66 w66Var) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            activity.getClass();
            zg9.a(activity, w66Var);
        }
    }

    @Override
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(w66.ON_CREATE);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        a(w66.ON_DESTROY);
        this.a = null;
    }

    @Override
    public final void onPause() {
        super.onPause();
        a(w66.ON_PAUSE);
    }

    @Override
    public final void onResume() {
        super.onResume();
        yt8 yt8Var = this.a;
        if (yt8Var != null) {
            ((zt8) yt8Var.b).a();
        }
        a(w66.ON_RESUME);
    }

    @Override
    public final void onStart() {
        super.onStart();
        yt8 yt8Var = this.a;
        if (yt8Var != null) {
            zt8 zt8Var = (zt8) yt8Var.b;
            int i = zt8Var.a + 1;
            zt8Var.a = i;
            if (i == 1 && zt8Var.d) {
                zt8Var.f.e(w66.ON_START);
                zt8Var.d = false;
            }
        }
        a(w66.ON_START);
    }

    @Override
    public final void onStop() {
        super.onStop();
        a(w66.ON_STOP);
    }
}
