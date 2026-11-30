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
                cv1Var.Ja = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv1Var.m1.invalidate();
                return;
            case 3:
                sl2 sl2Var = (sl2) obj;
                sl2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sl2Var.p.invalidate();
                return;
            case 4:
                dk3 dk3Var = (dk3) obj;
                dk3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = dk3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 5:
                dq3 dq3Var = (dq3) obj;
                dq3Var.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dq3Var.I = true;
                dq3Var.invalidate();
                return;
            case 6:
                ry9 ry9Var = ((ku5) obj).e.n1;
                int i = ry9Var.D1;
                if (i != -1 && (view = ry9Var.E1) != null) {
                    ry9Var.o1(i, view);
                    ry9Var.invalidate();
                    return;
                }
                return;
            case 7:
                ((iv5) obj).y = valueAnimator.getAnimatedFraction();
                return;
            case 8:
                MediaController mediaController = (MediaController) obj;
                mediaController.Q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mediaController.q0();
                return;
            case 9:
                fe7 fe7Var = (fe7) obj;
                fe7Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fe7Var.invalidate();
                for (int i2 = 0; i2 < 2; i2++) {
                    fe7Var.c[i2].setTranslationX(gl.V1(fe7Var.e, 0, -gl.M(62.0f)));
                    fe7Var.c[i2].setVisibility(0);
                    TextView textView = fe7Var.c[i2];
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
                    textView.setAlpha(gl.S1(f, f2, fe7Var.e));
                    fe7Var.d[i2].setTranslationX(gl.V1(fe7Var.e, 0, -gl.M(62.0f)));
                    fe7Var.d[i2].setVisibility(0);
                    TextView textView2 = fe7Var.d[i2];
                    if (i2 == 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    if (i2 == 1) {
                        f4 = 1.0f;
                    }
                    textView2.setAlpha(gl.S1(f3, f4, fe7Var.e));
                }
                return;
            case 10:
                rm8 rm8Var = (rm8) obj;
                rm8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rm8Var.e();
                return;
            case 11:
                ((nm8) obj).setOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 12:
                s5a s5aVar = (s5a) obj;
                s5aVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s5aVar.invalidate();
                return;
            case 13:
                vla vlaVar = (vla) obj;
                vlaVar.C0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vlaVar.invalidate();
                return;
            case 14:
                rsa rsaVar = (rsa) obj;
                rsaVar.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rsaVar.I = true;
                rsaVar.invalidate();
                return;
            case 15:
                ((ftb) obj).z0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 16:
                mlc mlcVar = (mlc) obj;
                View[] viewArr = mlcVar.e;
                if (mlcVar.y) {
                    float abs = 1.0f - (Math.abs(viewArr[0].getTranslationX()) / viewArr[0].getMeasuredWidth());
                    mlcVar.c = abs;
                    clc clcVar = mlcVar.N;
                    if (clcVar != null) {
                        clcVar.f(abs, mlcVar.d, mlcVar.b);
                    }
                }
                mlcVar.y(false);
                return;
            default:
                mmc mmcVar = (mmc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mmcVar.K = floatValue;
                lmc lmcVar = mmcVar.j0;
                if (lmcVar != null) {
                    ((omc) lmcVar).b.e0.d(mmcVar.Q, floatValue);
                }
                mmcVar.invalidate();
                return;
        }
    }
}
