package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
public final class v49 extends q94 {
    final w49 this$0;

    public static final class a extends q94 {
        final w49 this$0;

        public a(w49 w49Var) {
            this.this$0 = w49Var;
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            w49 w49Var = this.this$0;
            int i = w49Var.a + 1;
            w49Var.a = i;
            if (i == 1 && w49Var.d) {
                w49Var.f.e(ag6.ON_START);
                w49Var.d = false;
            }
        }
    }

    public v49(w49 w49Var) {
        this.this$0 = w49Var;
    }

    @Override
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = js9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((js9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        w49 w49Var = this.this$0;
        int i = w49Var.b - 1;
        w49Var.b = i;
        if (i == 0) {
            Handler handler = w49Var.e;
            handler.getClass();
            handler.postDelayed(w49Var.h, 700L);
        }
    }

    @Override
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        u49.a(activity, new a(this.this$0));
    }

    @Override
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        w49 w49Var = this.this$0;
        int i = w49Var.a - 1;
        w49Var.a = i;
        if (i == 0 && w49Var.c) {
            w49Var.f.e(ag6.ON_STOP);
            w49Var.d = true;
        }
    }
}
