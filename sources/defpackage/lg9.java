package defpackage;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
public class lg9 extends Fragment {
    public static final int b = 0;
    public mi4 a;

    public static final class a implements Application.ActivityLifecycleCallbacks {
        public static final kg9 Companion = new Object();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            kg9.a(activity);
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
            int i = lg9.b;
            jg9.a(activity, b66.ON_CREATE);
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            int i = lg9.b;
            jg9.a(activity, b66.ON_RESUME);
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            int i = lg9.b;
            jg9.a(activity, b66.ON_START);
        }

        @Override
        public void onActivityPreDestroyed(Activity activity) {
            activity.getClass();
            int i = lg9.b;
            jg9.a(activity, b66.ON_DESTROY);
        }

        @Override
        public void onActivityPrePaused(Activity activity) {
            activity.getClass();
            int i = lg9.b;
            jg9.a(activity, b66.ON_PAUSE);
        }

        @Override
        public void onActivityPreStopped(Activity activity) {
            activity.getClass();
            int i = lg9.b;
            jg9.a(activity, b66.ON_STOP);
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

    public final void a(b66 b66Var) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            activity.getClass();
            jg9.a(activity, b66Var);
        }
    }

    @Override
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(b66.ON_CREATE);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        a(b66.ON_DESTROY);
        this.a = null;
    }

    @Override
    public final void onPause() {
        super.onPause();
        a(b66.ON_PAUSE);
    }

    @Override
    public final void onResume() {
        super.onResume();
        mi4 mi4Var = this.a;
        if (mi4Var != null) {
            ((it8) mi4Var.b).a();
        }
        a(b66.ON_RESUME);
    }

    @Override
    public final void onStart() {
        super.onStart();
        mi4 mi4Var = this.a;
        if (mi4Var != null) {
            it8 it8Var = (it8) mi4Var.b;
            int i = it8Var.a + 1;
            it8Var.a = i;
            if (i == 1 && it8Var.d) {
                it8Var.f.e(b66.ON_START);
                it8Var.d = false;
            }
        }
        a(b66.ON_START);
    }

    @Override
    public final void onStop() {
        super.onStop();
        a(b66.ON_STOP);
    }
}
