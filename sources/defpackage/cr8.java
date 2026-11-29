package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
public final class cr8 extends w34 {
    final er8 this$0;

    public static final class a extends w34 {
        final er8 this$0;

        public a(er8 er8Var) {
            this.this$0 = er8Var;
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            er8 er8Var = this.this$0;
            int i = er8Var.a + 1;
            er8Var.a = i;
            if (i == 1 && er8Var.d) {
                er8Var.f.e(v46.ON_START);
                er8Var.d = false;
            }
        }
    }

    public cr8(er8 er8Var) {
        this.this$0 = er8Var;
    }

    @Override
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = ke9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((ke9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        er8 er8Var = this.this$0;
        int i = er8Var.b - 1;
        er8Var.b = i;
        if (i == 0) {
            Handler handler = er8Var.e;
            handler.getClass();
            handler.postDelayed(er8Var.h, 700L);
        }
    }

    @Override
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        br8.a(activity, new a(this.this$0));
    }

    @Override
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        er8 er8Var = this.this$0;
        int i = er8Var.a - 1;
        er8Var.a = i;
        if (i == 0 && er8Var.c) {
            er8Var.f.e(v46.ON_STOP);
            er8Var.d = true;
        }
    }
}
