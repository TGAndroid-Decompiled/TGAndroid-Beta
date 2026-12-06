package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
public final class lv8 extends z44 {
    final mv8 this$0;

    public static final class a extends z44 {
        final mv8 this$0;

        public a(mv8 mv8Var) {
            this.this$0 = mv8Var;
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            mv8 mv8Var = this.this$0;
            int i = mv8Var.a + 1;
            mv8Var.a = i;
            if (i == 1 && mv8Var.d) {
                mv8Var.f.e(k76.ON_START);
                mv8Var.d = false;
            }
        }
    }

    public lv8(mv8 mv8Var) {
        this.this$0 = mv8Var;
    }

    @Override
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = ri9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((ri9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        mv8 mv8Var = this.this$0;
        int i = mv8Var.b - 1;
        mv8Var.b = i;
        if (i == 0) {
            Handler handler = mv8Var.e;
            handler.getClass();
            handler.postDelayed(mv8Var.h, 700L);
        }
    }

    @Override
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        kv8.a(activity, new a(this.this$0));
    }

    @Override
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        mv8 mv8Var = this.this$0;
        int i = mv8Var.a - 1;
        mv8Var.a = i;
        if (i == 0 && mv8Var.c) {
            mv8Var.f.e(k76.ON_STOP);
            mv8Var.d = true;
        }
    }
}
