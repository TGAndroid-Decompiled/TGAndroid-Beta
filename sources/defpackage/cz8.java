package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
public final class cz8 extends q54 {
    final dz8 this$0;

    public static final class a extends q54 {
        final dz8 this$0;

        public a(dz8 dz8Var) {
            this.this$0 = dz8Var;
        }

        @Override
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            dz8 dz8Var = this.this$0;
            int i = dz8Var.a + 1;
            dz8Var.a = i;
            if (i == 1 && dz8Var.d) {
                dz8Var.f.e(ca6.ON_START);
                dz8Var.d = false;
            }
        }
    }

    public cz8(dz8 dz8Var) {
        this.this$0 = dz8Var;
    }

    @Override
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = pm9.b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((pm9) findFragmentByTag).a = this.this$0.n;
        }
    }

    @Override
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        dz8 dz8Var = this.this$0;
        int i = dz8Var.b - 1;
        dz8Var.b = i;
        if (i == 0) {
            Handler handler = dz8Var.e;
            handler.getClass();
            handler.postDelayed(dz8Var.h, 700L);
        }
    }

    @Override
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        bz8.a(activity, new a(this.this$0));
    }

    @Override
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        dz8 dz8Var = this.this$0;
        int i = dz8Var.a - 1;
        dz8Var.a = i;
        if (i == 0 && dz8Var.c) {
            dz8Var.f.e(ca6.ON_STOP);
            dz8Var.d = true;
        }
    }
}
