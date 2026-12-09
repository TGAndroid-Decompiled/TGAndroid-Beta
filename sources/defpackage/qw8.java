package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
public final class qw8 extends d54 {
    final rw8 this$0;

    public static final class a extends d54 {
        final rw8 this$0;

        public a(rw8 rw8Var) {
            this.this$0 = rw8Var;
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            rw8 rw8Var = this.this$0;
            int i = rw8Var.a + 1;
            rw8Var.a = i;
            if (i == 1 && rw8Var.d) {
                rw8Var.f.e(r86.ON_START);
                rw8Var.d = false;
            }
        }
    }

    public qw8(rw8 rw8Var) {
        this.this$0 = rw8Var;
    }

    @Override
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = wj9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((wj9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        rw8 rw8Var = this.this$0;
        int i = rw8Var.b - 1;
        rw8Var.b = i;
        if (i == 0) {
            Handler handler = rw8Var.e;
            handler.getClass();
            handler.postDelayed(rw8Var.h, 700L);
        }
    }

    @Override
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        pw8.a(activity, new a(this.this$0));
    }

    @Override
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        rw8 rw8Var = this.this$0;
        int i = rw8Var.a - 1;
        rw8Var.a = i;
        if (i == 0 && rw8Var.c) {
            rw8Var.f.e(r86.ON_STOP);
            rw8Var.d = true;
        }
    }
}
