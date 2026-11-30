package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.MediaController;
public final class ce0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public ce0(Object obj, byte b) {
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
                ((mb0) obj).setRoundRadius(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 1:
                gr0 gr0Var = (gr0) obj;
                gr0Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gr0Var.f.invalidate();
                return;
            case 2:
                cv1 cv1Var = (cv1) obj;
                cv1Var.Ka = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv1Var.m1.invalidate();
                return;
            case 3:
                tl2 tl2Var = (tl2) obj;
                tl2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tl2Var.p.invalidate();
                return;
            case 4:
                gk3 gk3Var = (gk3) obj;
                gk3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = gk3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 5:
                gq3 gq3Var = (gq3) obj;
                gq3Var.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gq3Var.I = true;
                gq3Var.invalidate();
                return;
            case 6:
                yz9 yz9Var = ((nv5) obj).e.n1;
                int i = yz9Var.D1;
                if (i != -1 && (view = yz9Var.E1) != null) {
                    yz9Var.o1(i, view);
                    yz9Var.invalidate();
                    return;
                }
                return;
            case 7:
                ((lw5) obj).y = valueAnimator.getAnimatedFraction();
                return;
            case 8:
                MediaController mediaController = (MediaController) obj;
                mediaController.Q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mediaController.p0();
                return;
            case 9:
                hf7 hf7Var = (hf7) obj;
                hf7Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hf7Var.invalidate();
                for (int i2 = 0; i2 < 2; i2++) {
                    hf7Var.c[i2].setTranslationX(hl.V1(hf7Var.e, 0, -hl.M(62.0f)));
                    hf7Var.c[i2].setVisibility(0);
                    TextView textView = hf7Var.c[i2];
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
                    textView.setAlpha(hl.S1(f, f2, hf7Var.e));
                    hf7Var.d[i2].setTranslationX(hl.V1(hf7Var.e, 0, -hl.M(62.0f)));
                    hf7Var.d[i2].setVisibility(0);
                    TextView textView2 = hf7Var.d[i2];
                    if (i2 == 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    if (i2 == 1) {
                        f4 = 1.0f;
                    }
                    textView2.setAlpha(hl.S1(f3, f4, hf7Var.e));
                }
                return;
            case 10:
                zn8 zn8Var = (zn8) obj;
                zn8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zn8Var.e();
                return;
            case 11:
                ((wn8) obj).setOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 12:
                z6a z6aVar = (z6a) obj;
                z6aVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z6aVar.invalidate();
                return;
            case 13:
                cna cnaVar = (cna) obj;
                cnaVar.C0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cnaVar.invalidate();
                return;
            case 14:
                zta ztaVar = (zta) obj;
                ztaVar.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ztaVar.I = true;
                ztaVar.invalidate();
                return;
            case 15:
                ((nub) obj).z0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 16:
                umc umcVar = (umc) obj;
                View[] viewArr = umcVar.e;
                if (umcVar.y) {
                    float abs = 1.0f - (Math.abs(viewArr[0].getTranslationX()) / viewArr[0].getMeasuredWidth());
                    umcVar.c = abs;
                    kmc kmcVar = umcVar.N;
                    if (kmcVar != null) {
                        kmcVar.f(abs, umcVar.d, umcVar.b);
                    }
                }
                umcVar.y(false);
                return;
            default:
                vnc vncVar = (vnc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vncVar.K = floatValue;
                unc uncVar = vncVar.j0;
                if (uncVar != null) {
                    ((xnc) uncVar).b.e0.d(vncVar.Q, floatValue);
                }
                vncVar.invalidate();
                return;
        }
    }
}
