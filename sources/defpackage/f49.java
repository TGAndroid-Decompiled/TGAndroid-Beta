package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
public final class f49 extends l84 {
    final g49 this$0;

    public static final class a extends l84 {
        final g49 this$0;

        public a(g49 g49Var) {
            this.this$0 = g49Var;
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            g49 g49Var = this.this$0;
            int i = g49Var.a + 1;
            g49Var.a = i;
            if (i == 1 && g49Var.d) {
                g49Var.f.e(ue6.ON_START);
                g49Var.d = false;
            }
        }
    }

    public f49(g49 g49Var) {
        this.this$0 = g49Var;
    }

    @Override
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = rr9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((rr9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        g49 g49Var = this.this$0;
        int i = g49Var.b - 1;
        g49Var.b = i;
        if (i == 0) {
            Handler handler = g49Var.e;
            handler.getClass();
            handler.postDelayed(g49Var.h, 700L);
        }
    }

    @Override
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        e49.a(activity, new a(this.this$0));
    }

    @Override
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        g49 g49Var = this.this$0;
        int i = g49Var.a - 1;
        g49Var.a = i;
        if (i == 0 && g49Var.c) {
            g49Var.f.e(ue6.ON_STOP);
            g49Var.d = true;
        }
    }
}
