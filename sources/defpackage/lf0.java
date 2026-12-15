package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.MediaController;
public final class lf0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public lf0(Object obj, byte b) {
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
                ((vc0) obj).setRoundRadius(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 1:
                ps0 ps0Var = (ps0) obj;
                ps0Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ps0Var.f.invalidate();
                return;
            case 2:
                gw1 gw1Var = (gw1) obj;
                gw1Var.Na = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gw1Var.m1.invalidate();
                return;
            case 3:
                vn2 vn2Var = (vn2) obj;
                vn2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vn2Var.p.invalidate();
                return;
            case 4:
                nm3 nm3Var = (nm3) obj;
                nm3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = nm3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 5:
                qs3 qs3Var = (qs3) obj;
                qs3Var.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qs3Var.I = true;
                qs3Var.invalidate();
                return;
            case 6:
                tc9 tc9Var = ((tz5) obj).e.j1;
                int i = tc9Var.D1;
                if (i != -1 && (view = tc9Var.E1) != null) {
                    tc9Var.s1(i, view);
                    tc9Var.invalidate();
                    return;
                }
                return;
            case 7:
                ((s06) obj).y = valueAnimator.getAnimatedFraction();
                return;
            case 8:
                MediaController mediaController = (MediaController) obj;
                mediaController.D1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mediaController.l0();
                return;
            case 9:
                lj7 lj7Var = (lj7) obj;
                lj7Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lj7Var.invalidate();
                for (int i2 = 0; i2 < 2; i2++) {
                    lj7Var.c[i2].setTranslationX(bm.X1(lj7Var.e, 0, -bm.M(62.0f)));
                    lj7Var.c[i2].setVisibility(0);
                    TextView textView = lj7Var.c[i2];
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
                    textView.setAlpha(bm.U1(f, f2, lj7Var.e));
                    lj7Var.d[i2].setTranslationX(bm.X1(lj7Var.e, 0, -bm.M(62.0f)));
                    lj7Var.d[i2].setVisibility(0);
                    TextView textView2 = lj7Var.d[i2];
                    if (i2 == 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    if (i2 == 1) {
                        f4 = 1.0f;
                    }
                    textView2.setAlpha(bm.U1(f3, f4, lj7Var.e));
                }
                return;
            case 10:
                ft8 ft8Var = (ft8) obj;
                ft8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ft8Var.e();
                return;
            case 11:
                ((ct8) obj).setOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 12:
                cca ccaVar = (cca) obj;
                ccaVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ccaVar.invalidate();
                return;
            case 13:
                qsa qsaVar = (qsa) obj;
                qsaVar.C0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qsaVar.invalidate();
                return;
            case 14:
                tza tzaVar = (tza) obj;
                tzaVar.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tzaVar.I = true;
                tzaVar.invalidate();
                return;
            case 15:
                ((p0c) obj).z0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 16:
                vsc vscVar = (vsc) obj;
                View[] viewArr = vscVar.e;
                if (vscVar.y) {
                    float abs = 1.0f - (Math.abs(viewArr[0].getTranslationX()) / viewArr[0].getMeasuredWidth());
                    vscVar.c = abs;
                    lsc lscVar = vscVar.N;
                    if (lscVar != null) {
                        lscVar.g(abs, vscVar.d, vscVar.b);
                    }
                }
                vscVar.x(false);
                return;
            default:
                wtc wtcVar = (wtc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wtcVar.K = floatValue;
                vtc vtcVar = wtcVar.j0;
                if (vtcVar != null) {
                    ((ytc) vtcVar).b.e0.d(wtcVar.Q, floatValue);
                }
                wtcVar.invalidate();
                return;
        }
    }
}
