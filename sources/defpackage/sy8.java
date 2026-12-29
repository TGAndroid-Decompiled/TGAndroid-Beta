package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
public final class sy8 extends x54 {
    final ty8 this$0;

    public static final class a extends x54 {
        final ty8 this$0;

        public a(ty8 ty8Var) {
            this.this$0 = ty8Var;
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            ty8 ty8Var = this.this$0;
            int i = ty8Var.a + 1;
            ty8Var.a = i;
            if (i == 1 && ty8Var.d) {
                ty8Var.f.e(x96.ON_START);
                ty8Var.d = false;
            }
        }
    }

    public sy8(ty8 ty8Var) {
        this.this$0 = ty8Var;
    }

    @Override
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = pl9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((pl9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        ty8 ty8Var = this.this$0;
        int i = ty8Var.b - 1;
        ty8Var.b = i;
        if (i == 0) {
            Handler handler = ty8Var.e;
            handler.getClass();
            handler.postDelayed(ty8Var.h, 700L);
        }
    }

    @Override
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        ry8.a(activity, new a(this.this$0));
    }

    @Override
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        ty8 ty8Var = this.this$0;
        int i = ty8Var.a - 1;
        ty8Var.a = i;
        if (i == 0 && ty8Var.c) {
            ty8Var.f.e(x96.ON_STOP);
            ty8Var.d = true;
        }
    }
}
