package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.MediaController;
public final class ff0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public ff0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        View view;
        float f;
        float f2;
        float f3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((pc0) obj).setRoundRadius(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 1:
                js0 js0Var = (js0) obj;
                js0Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                js0Var.f.invalidate();
                return;
            case 2:
                gw1 gw1Var = (gw1) obj;
                gw1Var.Ka = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gw1Var.m1.invalidate();
                return;
            case 3:
                en2 en2Var = (en2) obj;
                en2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                en2Var.p.invalidate();
                return;
            case 4:
                xl3 xl3Var = (xl3) obj;
                xl3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = xl3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 5:
                as3 as3Var = (as3) obj;
                as3Var.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                as3Var.I = true;
                as3Var.invalidate();
                return;
            case 6:
                j3a j3aVar = ((ux5) obj).e.j1;
                int i = j3aVar.D1;
                if (i != -1 && (view = j3aVar.E1) != null) {
                    j3aVar.s1(i, view);
                    j3aVar.invalidate();
                    return;
                }
                return;
            case 7:
                ((uy5) obj).y = valueAnimator.getAnimatedFraction();
                return;
            case 8:
                MediaController mediaController = (MediaController) obj;
                mediaController.Q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mediaController.p0();
                return;
            case 9:
                th7 th7Var = (th7) obj;
                th7Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                th7Var.invalidate();
                for (int i2 = 0; i2 < 2; i2++) {
                    th7Var.c[i2].setTranslationX(ul.W1(th7Var.e, 0, -ul.M(62.0f)));
                    th7Var.c[i2].setVisibility(0);
                    TextView textView = th7Var.c[i2];
                    float f4 = 0.0f;
                    if (i2 == 0) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    if (i2 == 1) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    textView.setAlpha(ul.T1(f, f2, th7Var.e));
                    th7Var.d[i2].setTranslationX(ul.W1(th7Var.e, 0, -ul.M(62.0f)));
                    th7Var.d[i2].setVisibility(0);
                    TextView textView2 = th7Var.d[i2];
                    if (i2 == 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    if (i2 == 1) {
                        f4 = 1.0f;
                    }
                    textView2.setAlpha(ul.T1(f3, f4, th7Var.e));
                }
                return;
            case 10:
                kr8 kr8Var = (kr8) obj;
                kr8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kr8Var.e();
                return;
            case 11:
                ((hr8) obj).setOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 12:
                kaa kaaVar = (kaa) obj;
                kaaVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kaaVar.invalidate();
                return;
            case 13:
                sqa sqaVar = (sqa) obj;
                sqaVar.C0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sqaVar.invalidate();
                return;
            case 14:
                txa txaVar = (txa) obj;
                txaVar.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                txaVar.I = true;
                txaVar.invalidate();
                return;
            case 15:
                ((jyb) obj).z0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 16:
                tqc tqcVar = (tqc) obj;
                View[] viewArr = tqcVar.e;
                if (tqcVar.y) {
                    float abs = 1.0f - (Math.abs(viewArr[0].getTranslationX()) / viewArr[0].getMeasuredWidth());
                    tqcVar.c = abs;
                    iqc iqcVar = tqcVar.N;
                    if (iqcVar != null) {
                        iqcVar.f(abs, tqcVar.d, tqcVar.b);
                    }
                }
                tqcVar.x(false);
                return;
            default:
                urc urcVar = (urc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                urcVar.K = floatValue;
                trc trcVar = urcVar.j0;
                if (trcVar != null) {
                    ((wrc) trcVar).b.e0.d(urcVar.Q, floatValue);
                }
                urcVar.invalidate();
                return;
        }
    }
}
