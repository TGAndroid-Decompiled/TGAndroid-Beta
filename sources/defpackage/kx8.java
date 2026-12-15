package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
public final class kx8 extends s54 {
    final mx8 this$0;

    public static final class a extends s54 {
        final mx8 this$0;

        public a(mx8 mx8Var) {
            this.this$0 = mx8Var;
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            mx8 mx8Var = this.this$0;
            int i = mx8Var.a + 1;
            mx8Var.a = i;
            if (i == 1 && mx8Var.d) {
                mx8Var.f.e(o96.ON_START);
                mx8Var.d = false;
            }
        }
    }

    public kx8(mx8 mx8Var) {
        this.this$0 = mx8Var;
    }

    @Override
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = sk9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((sk9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        mx8 mx8Var = this.this$0;
        int i = mx8Var.b - 1;
        mx8Var.b = i;
        if (i == 0) {
            Handler handler = mx8Var.e;
            handler.getClass();
            handler.postDelayed(mx8Var.h, 700L);
        }
    }

    @Override
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        jx8.a(activity, new a(this.this$0));
    }

    @Override
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        mx8 mx8Var = this.this$0;
        int i = mx8Var.a - 1;
        mx8Var.a = i;
        if (i == 0 && mx8Var.c) {
            mx8Var.f.e(o96.ON_STOP);
            mx8Var.d = true;
        }
    }
}
