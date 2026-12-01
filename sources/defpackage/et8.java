package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
public final class et8 extends z34 {
    final ft8 this$0;

    public static final class a extends z34 {
        final ft8 this$0;

        public a(ft8 ft8Var) {
            this.this$0 = ft8Var;
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            ft8 ft8Var = this.this$0;
            int i = ft8Var.a + 1;
            ft8Var.a = i;
            if (i == 1 && ft8Var.d) {
                ft8Var.f.e(a66.ON_START);
                ft8Var.d = false;
            }
        }
    }

    public et8(ft8 ft8Var) {
        this.this$0 = ft8Var;
    }

    @Override
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = ig9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((ig9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        ft8 ft8Var = this.this$0;
        int i = ft8Var.b - 1;
        ft8Var.b = i;
        if (i == 0) {
            Handler handler = ft8Var.e;
            handler.getClass();
            handler.postDelayed(ft8Var.h, 700L);
        }
    }

    @Override
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        dt8.a(activity, new a(this.this$0));
    }

    @Override
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        ft8 ft8Var = this.this$0;
        int i = ft8Var.a - 1;
        ft8Var.a = i;
        if (i == 0 && ft8Var.c) {
            ft8Var.f.e(a66.ON_STOP);
            ft8Var.d = true;
        }
    }
}
