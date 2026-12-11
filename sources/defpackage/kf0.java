package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.MediaController;
public final class kf0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public kf0(Object obj, byte b) {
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
                ((uc0) obj).setRoundRadius(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 1:
                ps0 ps0Var = (ps0) obj;
                ps0Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ps0Var.f.invalidate();
                return;
            case 2:
                hw1 hw1Var = (hw1) obj;
                hw1Var.Oa = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hw1Var.m1.invalidate();
                return;
            case 3:
                jn2 jn2Var = (jn2) obj;
                jn2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jn2Var.p.invalidate();
                return;
            case 4:
                am3 am3Var = (am3) obj;
                am3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = am3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 5:
                cs3 cs3Var = (cs3) obj;
                cs3Var.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cs3Var.I = true;
                cs3Var.invalidate();
                return;
            case 6:
                k3a k3aVar = ((xy5) obj).e.j1;
                int i = k3aVar.D1;
                if (i != -1 && (view = k3aVar.E1) != null) {
                    k3aVar.s1(i, view);
                    k3aVar.invalidate();
                    return;
                }
                return;
            case 7:
                ((wz5) obj).y = valueAnimator.getAnimatedFraction();
                return;
            case 8:
                MediaController mediaController = (MediaController) obj;
                mediaController.D1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mediaController.m0();
                return;
            case 9:
                oi7 oi7Var = (oi7) obj;
                oi7Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oi7Var.invalidate();
                for (int i2 = 0; i2 < 2; i2++) {
                    oi7Var.c[i2].setTranslationX(am.X1(oi7Var.e, 0, -am.M(62.0f)));
                    oi7Var.c[i2].setVisibility(0);
                    TextView textView = oi7Var.c[i2];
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
                    textView.setAlpha(am.U1(f, f2, oi7Var.e));
                    oi7Var.d[i2].setTranslationX(am.X1(oi7Var.e, 0, -am.M(62.0f)));
                    oi7Var.d[i2].setVisibility(0);
                    TextView textView2 = oi7Var.d[i2];
                    if (i2 == 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    if (i2 == 1) {
                        f4 = 1.0f;
                    }
                    textView2.setAlpha(am.U1(f3, f4, oi7Var.e));
                }
                return;
            case 10:
                fs8 fs8Var = (fs8) obj;
                fs8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fs8Var.e();
                return;
            case 11:
                ((cs8) obj).setOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 12:
                yaa yaaVar = (yaa) obj;
                yaaVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yaaVar.invalidate();
                return;
            case 13:
                hra hraVar = (hra) obj;
                hraVar.C0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hraVar.invalidate();
                return;
            case 14:
                jya jyaVar = (jya) obj;
                jyaVar.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jyaVar.I = true;
                jyaVar.invalidate();
                return;
            case 15:
                ((zyb) obj).z0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 16:
                crc crcVar = (crc) obj;
                View[] viewArr = crcVar.e;
                if (crcVar.y) {
                    float abs = 1.0f - (Math.abs(viewArr[0].getTranslationX()) / viewArr[0].getMeasuredWidth());
                    crcVar.c = abs;
                    sqc sqcVar = crcVar.N;
                    if (sqcVar != null) {
                        sqcVar.g(abs, crcVar.d, crcVar.b);
                    }
                }
                crcVar.v(false);
                return;
            default:
                dsc dscVar = (dsc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dscVar.K = floatValue;
                csc cscVar = dscVar.j0;
                if (cscVar != null) {
                    ((fsc) cscVar).b.e0.d(dscVar.Q, floatValue);
                }
                dscVar.invalidate();
                return;
        }
    }
}
