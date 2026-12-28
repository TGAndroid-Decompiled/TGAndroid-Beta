package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.MediaController;
public final class bg0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public bg0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        float f2;
        float f3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((od0) obj).setRoundRadius(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 1:
                yv1 yv1Var = (yv1) obj;
                yv1Var.Ua = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yv1Var.q1.invalidate();
                return;
            case 2:
                dn2 dn2Var = (dn2) obj;
                dn2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dn2Var.p.invalidate();
                return;
            case 3:
                zm3 zm3Var = (zm3) obj;
                zm3Var.L0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = zm3Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 4:
                it3 it3Var = (it3) obj;
                it3Var.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                it3Var.L = true;
                it3Var.invalidate();
                return;
            case 5:
                ((j06) obj).e.m1.G1();
                return;
            case 6:
                ((i16) obj).y = valueAnimator.getAnimatedFraction();
                return;
            case 7:
                MediaController mediaController = (MediaController) obj;
                mediaController.G1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mediaController.l0();
                return;
            case 8:
                jj7 jj7Var = (jj7) obj;
                jj7Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jj7Var.invalidate();
                for (int i = 0; i < 2; i++) {
                    jj7Var.c[i].setTranslationX(nm.Y1(jj7Var.e, 0, -nm.M(62.0f)));
                    jj7Var.c[i].setVisibility(0);
                    TextView textView = jj7Var.c[i];
                    float f4 = 0.0f;
                    if (i == 0) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    if (i == 1) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    textView.setAlpha(nm.V1(f, f2, jj7Var.e));
                    jj7Var.d[i].setTranslationX(nm.Y1(jj7Var.e, 0, -nm.M(62.0f)));
                    jj7Var.d[i].setVisibility(0);
                    TextView textView2 = jj7Var.d[i];
                    if (i == 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    if (i == 1) {
                        f4 = 1.0f;
                    }
                    textView2.setAlpha(nm.V1(f3, f4, jj7Var.e));
                }
                return;
            case 9:
                ct8 ct8Var = (ct8) obj;
                ct8Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ct8Var.e();
                return;
            case 10:
                ((ys8) obj).setOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 11:
                kba kbaVar = (kba) obj;
                kbaVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kbaVar.invalidate();
                return;
            case 12:
                xqa xqaVar = (xqa) obj;
                xqaVar.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xqaVar.invalidate();
                return;
            case 13:
                hya hyaVar = (hya) obj;
                hyaVar.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hyaVar.L = true;
                hyaVar.invalidate();
                return;
            case 14:
                ((ple) obj).C0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 15:
                tff tffVar = (tff) obj;
                View[] viewArr = tffVar.e;
                if (tffVar.y) {
                    float abs = 1.0f - (Math.abs(viewArr[0].getTranslationX()) / viewArr[0].getMeasuredWidth());
                    tffVar.c = abs;
                    jff jffVar = tffVar.Q;
                    if (jffVar != null) {
                        jffVar.g(abs, tffVar.d, tffVar.b);
                    }
                }
                tffVar.x(false);
                return;
            default:
                ugf ugfVar = (ugf) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ugfVar.N = floatValue;
                tgf tgfVar = ugfVar.m0;
                if (tgfVar != null) {
                    ((wgf) tgfVar).b.h0.d(ugfVar.T, floatValue);
                }
                ugfVar.invalidate();
                return;
        }
    }
}
