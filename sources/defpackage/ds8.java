package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
public final class ds8 extends d34 {
    final fs8 this$0;

    public static final class a extends d34 {
        final fs8 this$0;

        public a(fs8 fs8Var) {
            this.this$0 = fs8Var;
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            fs8 fs8Var = this.this$0;
            int i = fs8Var.a + 1;
            fs8Var.a = i;
            if (i == 1 && fs8Var.d) {
                fs8Var.f.e(d56.ON_START);
                fs8Var.d = false;
            }
        }
    }

    public ds8(fs8 fs8Var) {
        this.this$0 = fs8Var;
    }

    @Override
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = hf9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((hf9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        fs8 fs8Var = this.this$0;
        int i = fs8Var.b - 1;
        fs8Var.b = i;
        if (i == 0) {
            Handler handler = fs8Var.e;
            handler.getClass();
            handler.postDelayed(fs8Var.h, 700L);
        }
    }

    @Override
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        cs8.a(activity, new a(this.this$0));
    }

    @Override
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        fs8 fs8Var = this.this$0;
        int i = fs8Var.a - 1;
        fs8Var.a = i;
        if (i == 0 && fs8Var.c) {
            fs8Var.f.e(d56.ON_STOP);
            fs8Var.d = true;
        }
    }
}
