package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
public final class bx8 extends w54 {
    final cx8 this$0;

    public static final class a extends w54 {
        final cx8 this$0;

        public a(cx8 cx8Var) {
            this.this$0 = cx8Var;
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            cx8 cx8Var = this.this$0;
            int i = cx8Var.a + 1;
            cx8Var.a = i;
            if (i == 1 && cx8Var.d) {
                cx8Var.f.e(t96.ON_START);
                cx8Var.d = false;
            }
        }
    }

    public bx8(cx8 cx8Var) {
        this.this$0 = cx8Var;
    }

    @Override
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = xj9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((xj9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        cx8 cx8Var = this.this$0;
        int i = cx8Var.b - 1;
        cx8Var.b = i;
        if (i == 0) {
            Handler handler = cx8Var.e;
            handler.getClass();
            handler.postDelayed(cx8Var.h, 700L);
        }
    }

    @Override
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        ax8.a(activity, new a(this.this$0));
    }

    @Override
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        cx8 cx8Var = this.this$0;
        int i = cx8Var.a - 1;
        cx8Var.a = i;
        if (i == 0 && cx8Var.c) {
            cx8Var.f.e(t96.ON_STOP);
            cx8Var.d = true;
        }
    }
}
