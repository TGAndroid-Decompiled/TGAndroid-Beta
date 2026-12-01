package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.MediaController;
public final class me0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public me0(Object obj, byte b) {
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
                ((wb0) obj).setRoundRadius(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 1:
                rr0 rr0Var = (rr0) obj;
                rr0Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rr0Var.f.invalidate();
                return;
            case 2:
                ov1 ov1Var = (ov1) obj;
                ov1Var.Ka = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ov1Var.m1.invalidate();
                return;
            case 3:
                mm2 mm2Var = (mm2) obj;
                mm2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mm2Var.p.invalidate();
                return;
            case 4:
                yk3 yk3Var = (yk3) obj;
                yk3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = yk3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 5:
                br3 br3Var = (br3) obj;
                br3Var.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                br3Var.I = true;
                br3Var.invalidate();
                return;
            case 6:
                b1a b1aVar = ((mw5) obj).e.j1;
                int i = b1aVar.D1;
                if (i != -1 && (view = b1aVar.E1) != null) {
                    b1aVar.r1(i, view);
                    b1aVar.invalidate();
                    return;
                }
                return;
            case 7:
                ((kx5) obj).y = valueAnimator.getAnimatedFraction();
                return;
            case 8:
                MediaController mediaController = (MediaController) obj;
                mediaController.Q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mediaController.p0();
                return;
            case 9:
                jg7 jg7Var = (jg7) obj;
                jg7Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jg7Var.invalidate();
                for (int i2 = 0; i2 < 2; i2++) {
                    jg7Var.c[i2].setTranslationX(gl.V1(jg7Var.e, 0, -gl.M(62.0f)));
                    jg7Var.c[i2].setVisibility(0);
                    TextView textView = jg7Var.c[i2];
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
                    textView.setAlpha(gl.S1(f, f2, jg7Var.e));
                    jg7Var.d[i2].setTranslationX(gl.V1(jg7Var.e, 0, -gl.M(62.0f)));
                    jg7Var.d[i2].setVisibility(0);
                    TextView textView2 = jg7Var.d[i2];
                    if (i2 == 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    if (i2 == 1) {
                        f4 = 1.0f;
                    }
                    textView2.setAlpha(gl.S1(f3, f4, jg7Var.e));
                }
                return;
            case 10:
                ep8 ep8Var = (ep8) obj;
                ep8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ep8Var.e();
                return;
            case 11:
                ((bp8) obj).setOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 12:
                c8a c8aVar = (c8a) obj;
                c8aVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c8aVar.invalidate();
                return;
            case 13:
                ioa ioaVar = (ioa) obj;
                ioaVar.C0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ioaVar.invalidate();
                return;
            case 14:
                dva dvaVar = (dva) obj;
                dvaVar.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dvaVar.I = true;
                dvaVar.invalidate();
                return;
            case 15:
                ((svb) obj).z0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 16:
                xnc xncVar = (xnc) obj;
                View[] viewArr = xncVar.e;
                if (xncVar.y) {
                    float abs = 1.0f - (Math.abs(viewArr[0].getTranslationX()) / viewArr[0].getMeasuredWidth());
                    xncVar.c = abs;
                    nnc nncVar = xncVar.N;
                    if (nncVar != null) {
                        nncVar.f(abs, xncVar.d, xncVar.b);
                    }
                }
                xncVar.x(false);
                return;
            default:
                zoc zocVar = (zoc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zocVar.K = floatValue;
                yoc yocVar = zocVar.j0;
                if (yocVar != null) {
                    ((bpc) yocVar).b.e0.d(zocVar.Q, floatValue);
                }
                zocVar.invalidate();
                return;
        }
    }
}
