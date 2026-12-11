package defpackage;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
public class nj9 extends Fragment {
    public static final int b = 0;
    public tf8 a;

    public static final class a implements Application.ActivityLifecycleCallbacks {
        public static final mj9 Companion = new Object();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            mj9.a(activity);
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
            int i = nj9.b;
            lj9.a(activity, p86.ON_CREATE);
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            int i = nj9.b;
            lj9.a(activity, p86.ON_RESUME);
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            int i = nj9.b;
            lj9.a(activity, p86.ON_START);
        }

        @Override
        public void onActivityPreDestroyed(Activity activity) {
            activity.getClass();
            int i = nj9.b;
            lj9.a(activity, p86.ON_DESTROY);
        }

        @Override
        public void onActivityPrePaused(Activity activity) {
            activity.getClass();
            int i = nj9.b;
            lj9.a(activity, p86.ON_PAUSE);
        }

        @Override
        public void onActivityPreStopped(Activity activity) {
            activity.getClass();
            int i = nj9.b;
            lj9.a(activity, p86.ON_STOP);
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

    public final void a(p86 p86Var) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            activity.getClass();
            lj9.a(activity, p86Var);
        }
    }

    @Override
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(p86.ON_CREATE);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        a(p86.ON_DESTROY);
        this.a = null;
    }

    @Override
    public final void onPause() {
        super.onPause();
        a(p86.ON_PAUSE);
    }

    @Override
    public final void onResume() {
        super.onResume();
        tf8 tf8Var = this.a;
        if (tf8Var != null) {
            ((iw8) tf8Var.b).a();
        }
        a(p86.ON_RESUME);
    }

    @Override
    public final void onStart() {
        super.onStart();
        tf8 tf8Var = this.a;
        if (tf8Var != null) {
            iw8 iw8Var = (iw8) tf8Var.b;
            int i = iw8Var.a + 1;
            iw8Var.a = i;
            if (i == 1 && iw8Var.d) {
                iw8Var.f.e(p86.ON_START);
                iw8Var.d = false;
            }
        }
        a(p86.ON_START);
    }

    @Override
    public final void onStop() {
        super.onStop();
        a(p86.ON_STOP);
    }
}
