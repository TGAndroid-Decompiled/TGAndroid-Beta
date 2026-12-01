package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
public final class it8 extends z34 {
    final jt8 this$0;

    public static final class a extends z34 {
        final jt8 this$0;

        public a(jt8 jt8Var) {
            this.this$0 = jt8Var;
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            jt8 jt8Var = this.this$0;
            int i = jt8Var.a + 1;
            jt8Var.a = i;
            if (i == 1 && jt8Var.d) {
                jt8Var.f.e(a66.ON_START);
                jt8Var.d = false;
            }
        }
    }

    public it8(jt8 jt8Var) {
        this.this$0 = jt8Var;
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
        jt8 jt8Var = this.this$0;
        int i = jt8Var.b - 1;
        jt8Var.b = i;
        if (i == 0) {
            Handler handler = jt8Var.e;
            handler.getClass();
            handler.postDelayed(jt8Var.h, 700L);
        }
    }

    @Override
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        ht8.a(activity, new a(this.this$0));
    }

    @Override
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        jt8 jt8Var = this.this$0;
        int i = jt8Var.a - 1;
        jt8Var.a = i;
        if (i == 0 && jt8Var.c) {
            jt8Var.f.e(a66.ON_STOP);
            jt8Var.d = true;
        }
    }
}
