package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
public final class vq8 extends a34 {
    final wq8 this$0;

    public static final class a extends a34 {
        final wq8 this$0;

        public a(wq8 wq8Var) {
            this.this$0 = wq8Var;
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            wq8 wq8Var = this.this$0;
            int i = wq8Var.a + 1;
            wq8Var.a = i;
            if (i == 1 && wq8Var.d) {
                wq8Var.f.e(a46.ON_START);
                wq8Var.d = false;
            }
        }
    }

    public vq8(wq8 wq8Var) {
        this.this$0 = wq8Var;
    }

    @Override
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = ae9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((ae9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        wq8 wq8Var = this.this$0;
        int i = wq8Var.b - 1;
        wq8Var.b = i;
        if (i == 0) {
            Handler handler = wq8Var.e;
            handler.getClass();
            handler.postDelayed(wq8Var.h, 700L);
        }
    }

    @Override
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        uq8.a(activity, new a(this.this$0));
    }

    @Override
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        wq8 wq8Var = this.this$0;
        int i = wq8Var.a - 1;
        wq8Var.a = i;
        if (i == 0 && wq8Var.c) {
            wq8Var.f.e(a46.ON_STOP);
            wq8Var.d = true;
        }
    }
}
