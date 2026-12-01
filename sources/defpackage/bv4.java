package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.OvershootInterpolator;
public final class bv4 implements Runnable {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public bv4(Object obj, float f, float f2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = f2;
    }

    @Override
    public final void run() {
        View view;
        byte b = this.a;
        float f = this.c;
        float f2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                cv4 cv4Var = (cv4) obj;
                hv4 hv4Var = cv4Var.b;
                ValueAnimator valueAnimator = hv4Var.d0;
                zu4 zu4Var = hv4Var.i0;
                zu4 zu4Var2 = hv4Var.h0;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    hv4Var.d0.cancel();
                    hv4Var.d0 = null;
                }
                AnimatorSet animatorSet = hv4Var.e0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    hv4Var.e0.cancel();
                    hv4Var.e0 = null;
                }
                if (Math.abs(hv4Var.b.d) > 10.0f) {
                    hv4Var.l();
                    return;
                }
                gl.r(hv4Var.f0);
                hv4Var.e0 = new AnimatorSet();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(hv4Var.b.d, f2);
                ofFloat.addUpdateListener(zu4Var2);
                ofFloat.setDuration(220L);
                q53 q53Var = q53.h;
                ofFloat.setInterpolator(q53Var);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 0.0f);
                ofFloat2.addUpdateListener(zu4Var2);
                ofFloat2.setStartDelay(220L);
                ofFloat2.setDuration(600L);
                OvershootInterpolator overshootInterpolator = gl.H;
                ofFloat2.setInterpolator(overshootInterpolator);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(hv4Var.b.i, f);
                ofFloat3.addUpdateListener(zu4Var);
                ofFloat3.setDuration(220L);
                ofFloat3.setInterpolator(q53Var);
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, 0.0f);
                ofFloat4.addUpdateListener(zu4Var);
                ofFloat4.setStartDelay(220L);
                ofFloat4.setDuration(600L);
                ofFloat4.setInterpolator(overshootInterpolator);
                hv4Var.e0.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4);
                hv4Var.e0.addListener(new rh2(cv4Var, (byte) 25));
                hv4Var.e0.start();
                return;
            default:
                tb9 tb9Var = (tb9) ((jx5) obj).b;
                if (tb9Var.d1 != null && (view = tb9Var.M1) != null) {
                    tb9Var.q1(view, f2, f, true);
                    tb9Var.d1 = null;
                    return;
                }
                return;
        }
    }
}
