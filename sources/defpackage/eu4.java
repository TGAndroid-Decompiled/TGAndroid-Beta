package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.OvershootInterpolator;
public final class eu4 implements Runnable {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public eu4(Object obj, float f, float f2, byte b) {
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
                fu4 fu4Var = (fu4) obj;
                ku4 ku4Var = fu4Var.b;
                ValueAnimator valueAnimator = ku4Var.d0;
                cu4 cu4Var = ku4Var.i0;
                cu4 cu4Var2 = ku4Var.h0;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    ku4Var.d0.cancel();
                    ku4Var.d0 = null;
                }
                AnimatorSet animatorSet = ku4Var.e0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    ku4Var.e0.cancel();
                    ku4Var.e0 = null;
                }
                if (Math.abs(ku4Var.b.d) > 10.0f) {
                    ku4Var.l();
                    return;
                }
                hl.r(ku4Var.f0);
                ku4Var.e0 = new AnimatorSet();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(ku4Var.b.d, f2);
                ofFloat.addUpdateListener(cu4Var2);
                ofFloat.setDuration(220L);
                v43 v43Var = v43.h;
                ofFloat.setInterpolator(v43Var);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 0.0f);
                ofFloat2.addUpdateListener(cu4Var2);
                ofFloat2.setStartDelay(220L);
                ofFloat2.setDuration(600L);
                OvershootInterpolator overshootInterpolator = hl.H;
                ofFloat2.setInterpolator(overshootInterpolator);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(ku4Var.b.i, f);
                ofFloat3.addUpdateListener(cu4Var);
                ofFloat3.setDuration(220L);
                ofFloat3.setInterpolator(v43Var);
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, 0.0f);
                ofFloat4.addUpdateListener(cu4Var);
                ofFloat4.setStartDelay(220L);
                ofFloat4.setDuration(600L);
                ofFloat4.setInterpolator(overshootInterpolator);
                ku4Var.e0.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4);
                ku4Var.e0.addListener(new mn2(fu4Var, (byte) 23));
                ku4Var.e0.start();
                return;
            default:
                ra9 ra9Var = (ra9) ((kw5) obj).b;
                if (ra9Var.d1 != null && (view = ra9Var.M1) != null) {
                    ra9Var.n1(view, f2, f, true);
                    ra9Var.d1 = null;
                    return;
                }
                return;
        }
    }
}
