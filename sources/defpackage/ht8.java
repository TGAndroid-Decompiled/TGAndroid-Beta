package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
public final class ht8 extends a44 {
    final it8 this$0;

    public static final class a extends a44 {
        final it8 this$0;

        public a(it8 it8Var) {
            this.this$0 = it8Var;
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            it8 it8Var = this.this$0;
            int i = it8Var.a + 1;
            it8Var.a = i;
            if (i == 1 && it8Var.d) {
                it8Var.f.e(b66.ON_START);
                it8Var.d = false;
            }
        }
    }

    public ht8(it8 it8Var) {
        this.this$0 = it8Var;
    }

    @Override
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = lg9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((lg9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        it8 it8Var = this.this$0;
        int i = it8Var.b - 1;
        it8Var.b = i;
        if (i == 0) {
            Handler handler = it8Var.e;
            handler.getClass();
            handler.postDelayed(it8Var.h, 700L);
        }
    }

    @Override
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        gt8.a(activity, new a(this.this$0));
    }

    @Override
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        it8 it8Var = this.this$0;
        int i = it8Var.a - 1;
        it8Var.a = i;
        if (i == 0 && it8Var.c) {
            it8Var.f.e(b66.ON_STOP);
            it8Var.d = true;
        }
    }
}
