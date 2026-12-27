package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.MediaController;
public final class ug0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public ug0(Object obj, byte b) {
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
                ((ee0) obj).setRoundRadius(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 1:
                rx1 rx1Var = (rx1) obj;
                rx1Var.Ua = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rx1Var.q1.invalidate();
                return;
            case 2:
                sp2 sp2Var = (sp2) obj;
                sp2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sp2Var.p.invalidate();
                return;
            case 3:
                zp3 zp3Var = (zp3) obj;
                zp3Var.L0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = zp3Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 4:
                kw3 kw3Var = (kw3) obj;
                kw3Var.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kw3Var.L = true;
                kw3Var.invalidate();
                return;
            case 5:
                ((b66) obj).e.m1.G1();
                return;
            case 6:
                ((a76) obj).y = valueAnimator.getAnimatedFraction();
                return;
            case 7:
                MediaController mediaController = (MediaController) obj;
                mediaController.G1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mediaController.l0();
                return;
            case 8:
                nq7 nq7Var = (nq7) obj;
                nq7Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nq7Var.invalidate();
                for (int i = 0; i < 2; i++) {
                    nq7Var.c[i].setTranslationX(an.Y1(nq7Var.e, 0, -an.M(62.0f)));
                    nq7Var.c[i].setVisibility(0);
                    TextView textView = nq7Var.c[i];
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
                    textView.setAlpha(an.V1(f, f2, nq7Var.e));
                    nq7Var.d[i].setTranslationX(an.Y1(nq7Var.e, 0, -an.M(62.0f)));
                    nq7Var.d[i].setVisibility(0);
                    TextView textView2 = nq7Var.d[i];
                    if (i == 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    if (i == 1) {
                        f4 = 1.0f;
                    }
                    textView2.setAlpha(an.V1(f3, f4, nq7Var.e));
                }
                return;
            case 9:
                n19 n19Var = (n19) obj;
                n19Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n19Var.e();
                return;
            case 10:
                ((j19) obj).setOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 11:
                mla mlaVar = (mla) obj;
                mlaVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mlaVar.invalidate();
                return;
            case 12:
                v1b v1bVar = (v1b) obj;
                v1bVar.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v1bVar.invalidate();
                return;
            case 13:
                j9b j9bVar = (j9b) obj;
                j9bVar.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j9bVar.L = true;
                j9bVar.invalidate();
                return;
            case 14:
                ((jud) obj).C0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 15:
                fpe fpeVar = (fpe) obj;
                View[] viewArr = fpeVar.e;
                if (fpeVar.y) {
                    float abs = 1.0f - (Math.abs(viewArr[0].getTranslationX()) / viewArr[0].getMeasuredWidth());
                    fpeVar.c = abs;
                    voe voeVar = fpeVar.Q;
                    if (voeVar != null) {
                        voeVar.g(abs, fpeVar.d, fpeVar.b);
                    }
                }
                fpeVar.w(false);
                return;
            default:
                gqe gqeVar = (gqe) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gqeVar.N = floatValue;
                fqe fqeVar = gqeVar.m0;
                if (fqeVar != null) {
                    ((iqe) fqeVar).b.h0.d(gqeVar.T, floatValue);
                }
                gqeVar.invalidate();
                return;
        }
    }
}
