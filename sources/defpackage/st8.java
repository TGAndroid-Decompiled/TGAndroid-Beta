package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
public final class st8 extends z34 {
    final tt8 this$0;

    public static final class a extends z34 {
        final tt8 this$0;

        public a(tt8 tt8Var) {
            this.this$0 = tt8Var;
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            tt8 tt8Var = this.this$0;
            int i = tt8Var.a + 1;
            tt8Var.a = i;
            if (i == 1 && tt8Var.d) {
                tt8Var.f.e(m66.ON_START);
                tt8Var.d = false;
            }
        }
    }

    public st8(tt8 tt8Var) {
        this.this$0 = tt8Var;
    }

    @Override
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = eg9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((eg9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        tt8 tt8Var = this.this$0;
        int i = tt8Var.b - 1;
        tt8Var.b = i;
        if (i == 0) {
            Handler handler = tt8Var.e;
            handler.getClass();
            handler.postDelayed(tt8Var.h, 700L);
        }
    }

    @Override
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        rt8.a(activity, new a(this.this$0));
    }

    @Override
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        tt8 tt8Var = this.this$0;
        int i = tt8Var.a - 1;
        tt8Var.a = i;
        if (i == 0 && tt8Var.c) {
            tt8Var.f.e(m66.ON_STOP);
            tt8Var.d = true;
        }
    }
}
