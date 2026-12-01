package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class dh4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public dh4(ix5 ix5Var, RectF rectF) {
        this.a = (byte) 18;
        this.b = ix5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        float f2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                gh4 gh4Var = (gh4) obj;
                gh4Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gh4Var.invalidate();
                return;
            case 1:
                ((gi4) obj).f(valueAnimator);
                return;
            case 2:
                gi4 gi4Var = ((yh4) obj).F;
                gi4Var.G.invalidate();
                gi4Var.invalidate();
                return;
            case 3:
                fj4 fj4Var = (fj4) obj;
                fj4Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ImageView imageView = fj4Var.c;
                imageView.setAlpha(floatValue);
                float f3 = (floatValue * 0.5f) + 0.5f;
                imageView.setScaleX(f3);
                imageView.setScaleY(f3);
                View view = fj4Var.f;
                float f4 = 1.0f - floatValue;
                view.setAlpha(f4);
                float f5 = (f4 * 0.5f) + 0.5f;
                view.setScaleX(f5);
                view.setScaleY(f5);
                return;
            case 4:
                qm4 qm4Var = (qm4) obj;
                qm4Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qm4Var.i();
                return;
            case 5:
                rm4 rm4Var = (rm4) obj;
                rm4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rm4Var.invalidate();
                return;
            case 6:
                ((xn4) obj).o.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 7:
                ((hw4) obj).h1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 8:
                jc5 jc5Var = (jc5) obj;
                jc5Var.K2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jc5Var.E1(true);
                jc5Var.k1.invalidate();
                jc5Var.F1.invalidate();
                return;
            case 9:
                wb5 wb5Var = (wb5) obj;
                wb5Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wb5Var.a.invalidate();
                return;
            case 10:
                zb5 zb5Var = (zb5) obj;
                zb5Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jc5 jc5Var2 = zb5Var.L;
                jc5Var2.F1.invalidate();
                jc5Var2.P3.invalidate();
                jc5Var2.b.invalidate();
                jc5Var2.A1();
                return;
            case 11:
                sd5 sd5Var = (sd5) obj;
                qd5 qd5Var = sd5Var.a;
                if (!sd5Var.H) {
                    float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    sd5Var.d0 = floatValue2;
                    sd5Var.W.setPinnedProgress(floatValue2);
                    qd5Var.setScaleX(1.0f - (sd5Var.d0 * 0.6f));
                    qd5Var.setScaleY(1.0f - (sd5Var.d0 * 0.6f));
                    if (sd5Var.Y) {
                        sd5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ae5 ae5Var = (ae5) obj;
                ae5Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ae5Var.d();
                return;
            case 13:
                bg5 bg5Var = (bg5) obj;
                ne0 ne0Var = bg5Var.a;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (bg5Var.I) {
                    f = 1.0f - (0.18f * floatValue3);
                } else {
                    f = 0.82f + (0.18f * floatValue3);
                }
                ne0Var.setScaleX(f);
                ne0Var.setScaleY(f);
                if (!bg5Var.I) {
                    floatValue3 = 1.0f - floatValue3;
                }
                bg5Var.J = floatValue3;
                bg5Var.invalidate();
                return;
            case 14:
                lj5 lj5Var = (lj5) obj;
                lj5Var.A0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                lj5Var.invalidate();
                return;
            case 15:
                ar5 ar5Var = (ar5) obj;
                ar5Var.getClass();
                ar5Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 16:
                nw5 nw5Var = (nw5) obj;
                nw5Var.X1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nw5Var.b.invalidate();
                return;
            case 17:
                nw5 nw5Var2 = ((mw5) obj).e;
                nw5Var2.a2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                nw5Var2.b.invalidate();
                return;
            case 18:
                ix5 ix5Var = (ix5) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ex5 ex5Var = ix5Var.C;
                if (ex5Var != null) {
                    ex5Var.setProgress(floatValue4);
                }
                ix5Var.y(floatValue4);
                return;
            case 19:
                ((ex5) obj).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 20:
                qz5 qz5Var = (qz5) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qz5Var.s = floatValue5;
                qz5Var.d(floatValue5);
                return;
            case 21:
                LimitPreviewView limitPreviewView = (LimitPreviewView) obj;
                int i = LimitPreviewView.p0;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue6 < 0.5f) {
                    f2 = (floatValue6 / 0.5f) * (-7.0f);
                } else {
                    f2 = (1.0f - ((floatValue6 - 0.5f) / 0.5f)) * (-7.0f);
                }
                limitPreviewView.c0 = f2;
                return;
            case 22:
                zb6 zb6Var = (zb6) obj;
                zb6Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zb6Var.invalidateSelf();
                return;
            case 23:
                k98 k98Var = (k98) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k98Var.c.setAlpha(floatValue7);
                k98Var.a.setAlpha(gl.S1(0.0f, 0.5f, floatValue7));
                k98Var.invalidate();
                return;
            case 24:
                ((vc6) obj).invalidate();
                return;
            case 25:
                oc6 oc6Var = (oc6) obj;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Drawable drawable = oc6Var.e;
                if (drawable != null) {
                    drawable.setAlpha((int) (gl.S1(oc6Var.f, 1.0f, floatValue8) * 255.0f));
                    oc6Var.h.invalidate();
                    return;
                }
                return;
            case 26:
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oc6 oc6Var2 = (oc6) ((gd5) obj).b;
                Drawable drawable2 = oc6Var2.e;
                if (drawable2 != null) {
                    drawable2.setAlpha((int) (gl.S1(1.0f, oc6Var2.f, floatValue9) * 255.0f));
                    oc6Var2.h.invalidate();
                    return;
                }
                return;
            case 27:
                ((bg6) obj).u0();
                return;
            case 28:
                ((sg8) obj).L.f0.invalidate();
                return;
            default:
                ((ym7) obj).invalidate();
                return;
        }
    }

    public dh4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
