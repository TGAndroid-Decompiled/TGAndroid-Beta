package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
public final class mx8 extends s54 {
    final ox8 this$0;

    public static final class a extends s54 {
        final ox8 this$0;

        public a(ox8 ox8Var) {
            this.this$0 = ox8Var;
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            ox8 ox8Var = this.this$0;
            int i = ox8Var.a + 1;
            ox8Var.a = i;
            if (i == 1 && ox8Var.d) {
                ox8Var.f.e(q96.ON_START);
                ox8Var.d = false;
            }
        }
    }

    public mx8(ox8 ox8Var) {
        this.this$0 = ox8Var;
    }

    @Override
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = uk9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((uk9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        ox8 ox8Var = this.this$0;
        int i = ox8Var.b - 1;
        ox8Var.b = i;
        if (i == 0) {
            Handler handler = ox8Var.e;
            handler.getClass();
            handler.postDelayed(ox8Var.h, 700L);
        }
    }

    @Override
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        lx8.a(activity, new a(this.this$0));
    }

    @Override
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        ox8 ox8Var = this.this$0;
        int i = ox8Var.a - 1;
        ox8Var.a = i;
        if (i == 0 && ox8Var.c) {
            ox8Var.f.e(q96.ON_STOP);
            ox8Var.d = true;
        }
    }
}
