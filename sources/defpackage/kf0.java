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
                os0 os0Var = (os0) obj;
                os0Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                os0Var.f.invalidate();
                return;
            case 2:
                kw1 kw1Var = (kw1) obj;
                kw1Var.Ka = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kw1Var.m1.invalidate();
                return;
            case 3:
                jn2 jn2Var = (jn2) obj;
                jn2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jn2Var.p.invalidate();
                return;
            case 4:
                bm3 bm3Var = (bm3) obj;
                bm3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view2 = bm3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 5:
                es3 es3Var = (es3) obj;
                es3Var.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                es3Var.I = true;
                es3Var.invalidate();
                return;
            case 6:
                t3a t3aVar = ((zy5) obj).e.j1;
                int i = t3aVar.D1;
                if (i != -1 && (view = t3aVar.E1) != null) {
                    t3aVar.s1(i, view);
                    t3aVar.invalidate();
                    return;
                }
                return;
            case 7:
                ((yz5) obj).y = valueAnimator.getAnimatedFraction();
                return;
            case 8:
                MediaController mediaController = (MediaController) obj;
                mediaController.Q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mediaController.p0();
                return;
            case 9:
                aj7 aj7Var = (aj7) obj;
                aj7Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aj7Var.invalidate();
                for (int i2 = 0; i2 < 2; i2++) {
                    aj7Var.c[i2].setTranslationX(bm.X1(aj7Var.e, 0, -bm.M(62.0f)));
                    aj7Var.c[i2].setVisibility(0);
                    TextView textView = aj7Var.c[i2];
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
                    textView.setAlpha(bm.U1(f, f2, aj7Var.e));
                    aj7Var.d[i2].setTranslationX(bm.X1(aj7Var.e, 0, -bm.M(62.0f)));
                    aj7Var.d[i2].setVisibility(0);
                    TextView textView2 = aj7Var.d[i2];
                    if (i2 == 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    if (i2 == 1) {
                        f4 = 1.0f;
                    }
                    textView2.setAlpha(bm.U1(f3, f4, aj7Var.e));
                }
                return;
            case 10:
                ps8 ps8Var = (ps8) obj;
                ps8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ps8Var.e();
                return;
            case 11:
                ((ms8) obj).setOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 12:
                fba fbaVar = (fba) obj;
                fbaVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fbaVar.invalidate();
                return;
            case 13:
                ora oraVar = (ora) obj;
                oraVar.C0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oraVar.invalidate();
                return;
            case 14:
                pya pyaVar = (pya) obj;
                pyaVar.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pyaVar.I = true;
                pyaVar.invalidate();
                return;
            case 15:
                ((dzb) obj).z0.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 16:
                mrc mrcVar = (mrc) obj;
                View[] viewArr = mrcVar.e;
                if (mrcVar.y) {
                    float abs = 1.0f - (Math.abs(viewArr[0].getTranslationX()) / viewArr[0].getMeasuredWidth());
                    mrcVar.c = abs;
                    crc crcVar = mrcVar.N;
                    if (crcVar != null) {
                        crcVar.f(abs, mrcVar.d, mrcVar.b);
                    }
                }
                mrcVar.w(false);
                return;
            default:
                msc mscVar = (msc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mscVar.K = floatValue;
                lsc lscVar = mscVar.j0;
                if (lscVar != null) {
                    ((osc) lscVar).b.e0.d(mscVar.Q, floatValue);
                }
                mscVar.invalidate();
                return;
        }
    }
}
