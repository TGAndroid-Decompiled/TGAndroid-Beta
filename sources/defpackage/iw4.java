package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.OvershootInterpolator;
public final class iw4 implements Runnable {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public iw4(Object obj, float f, float f2, byte b) {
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
                jw4 jw4Var = (jw4) obj;
                ow4 ow4Var = jw4Var.b;
                ValueAnimator valueAnimator = ow4Var.d0;
                gw4 gw4Var = ow4Var.i0;
                gw4 gw4Var2 = ow4Var.h0;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    ow4Var.d0.cancel();
                    ow4Var.d0 = null;
                }
                AnimatorSet animatorSet = ow4Var.e0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    ow4Var.e0.cancel();
                    ow4Var.e0 = null;
                }
                if (Math.abs(ow4Var.b.d) > 10.0f) {
                    ow4Var.l();
                    return;
                }
                ul.r(ow4Var.f0);
                ow4Var.e0 = new AnimatorSet();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(ow4Var.b.d, f2);
                ofFloat.addUpdateListener(gw4Var2);
                ofFloat.setDuration(220L);
                n63 n63Var = n63.h;
                ofFloat.setInterpolator(n63Var);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 0.0f);
                ofFloat2.addUpdateListener(gw4Var2);
                ofFloat2.setStartDelay(220L);
                ofFloat2.setDuration(600L);
                OvershootInterpolator overshootInterpolator = ul.H;
                ofFloat2.setInterpolator(overshootInterpolator);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(ow4Var.b.i, f);
                ofFloat3.addUpdateListener(gw4Var);
                ofFloat3.setDuration(220L);
                ofFloat3.setInterpolator(n63Var);
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, 0.0f);
                ofFloat4.addUpdateListener(gw4Var);
                ofFloat4.setStartDelay(220L);
                ofFloat4.setDuration(600L);
                ofFloat4.setInterpolator(overshootInterpolator);
                ow4Var.e0.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4);
                ow4Var.e0.addListener(new ji2(jw4Var, (byte) 29));
                ow4Var.e0.start();
                return;
            default:
                ce9 ce9Var = (ce9) ((ty5) obj).b;
                if (ce9Var.d1 != null && (view = ce9Var.M1) != null) {
                    ce9Var.r1(view, f2, f, true);
                    ce9Var.d1 = null;
                    return;
                }
                return;
        }
    }
}
