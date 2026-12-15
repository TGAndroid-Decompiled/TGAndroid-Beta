package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
public final class gx8 extends p54 {
    final ix8 this$0;

    public static final class a extends p54 {
        final ix8 this$0;

        public a(ix8 ix8Var) {
            this.this$0 = ix8Var;
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            ix8 ix8Var = this.this$0;
            int i = ix8Var.a + 1;
            ix8Var.a = i;
            if (i == 1 && ix8Var.d) {
                ix8Var.f.e(l96.ON_START);
                ix8Var.d = false;
            }
        }
    }

    public gx8(ix8 ix8Var) {
        this.this$0 = ix8Var;
    }

    @Override
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = ok9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((ok9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        ix8 ix8Var = this.this$0;
        int i = ix8Var.b - 1;
        ix8Var.b = i;
        if (i == 0) {
            Handler handler = ix8Var.e;
            handler.getClass();
            handler.postDelayed(ix8Var.h, 700L);
        }
    }

    @Override
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        fx8.a(activity, new a(this.this$0));
    }

    @Override
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        ix8 ix8Var = this.this$0;
        int i = ix8Var.a - 1;
        ix8Var.a = i;
        if (i == 0 && ix8Var.c) {
            ix8Var.f.e(l96.ON_STOP);
            ix8Var.d = true;
        }
    }
}
