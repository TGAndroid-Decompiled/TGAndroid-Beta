package defpackage;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
public class js9 extends Fragment {
    public static final int b = 0;
    public ap8 a;

    public static final class a implements Application.ActivityLifecycleCallbacks {
        public static final is9 Companion = new Object();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            is9.a(activity);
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
            int i = js9.b;
            hs9.a(activity, ag6.ON_CREATE);
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            int i = js9.b;
            hs9.a(activity, ag6.ON_RESUME);
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            int i = js9.b;
            hs9.a(activity, ag6.ON_START);
        }

        @Override
        public void onActivityPreDestroyed(Activity activity) {
            activity.getClass();
            int i = js9.b;
            hs9.a(activity, ag6.ON_DESTROY);
        }

        @Override
        public void onActivityPrePaused(Activity activity) {
            activity.getClass();
            int i = js9.b;
            hs9.a(activity, ag6.ON_PAUSE);
        }

        @Override
        public void onActivityPreStopped(Activity activity) {
            activity.getClass();
            int i = js9.b;
            hs9.a(activity, ag6.ON_STOP);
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

    public final void a(ag6 ag6Var) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            activity.getClass();
            hs9.a(activity, ag6Var);
        }
    }

    @Override
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(ag6.ON_CREATE);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        a(ag6.ON_DESTROY);
        this.a = null;
    }

    @Override
    public final void onPause() {
        super.onPause();
        a(ag6.ON_PAUSE);
    }

    @Override
    public final void onResume() {
        super.onResume();
        ap8 ap8Var = this.a;
        if (ap8Var != null) {
            ((w49) ap8Var.b).a();
        }
        a(ag6.ON_RESUME);
    }

    @Override
    public final void onStart() {
        super.onStart();
        ap8 ap8Var = this.a;
        if (ap8Var != null) {
            w49 w49Var = (w49) ap8Var.b;
            int i = w49Var.a + 1;
            w49Var.a = i;
            if (i == 1 && w49Var.d) {
                w49Var.f.e(ag6.ON_START);
                w49Var.d = false;
            }
        }
        a(ag6.ON_START);
    }

    @Override
    public final void onStop() {
        super.onStop();
        a(ag6.ON_STOP);
    }
}
