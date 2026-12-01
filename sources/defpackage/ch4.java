package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class ch4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public ch4(hx5 hx5Var, RectF rectF) {
        this.a = (byte) 18;
        this.b = hx5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        float f2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                fh4 fh4Var = (fh4) obj;
                fh4Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fh4Var.invalidate();
                return;
            case 1:
                ((fi4) obj).f(valueAnimator);
                return;
            case 2:
                fi4 fi4Var = ((xh4) obj).F;
                fi4Var.G.invalidate();
                fi4Var.invalidate();
                return;
            case 3:
                ej4 ej4Var = (ej4) obj;
                ej4Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ImageView imageView = ej4Var.c;
                imageView.setAlpha(floatValue);
                float f3 = (floatValue * 0.5f) + 0.5f;
                imageView.setScaleX(f3);
                imageView.setScaleY(f3);
                View view = ej4Var.f;
                float f4 = 1.0f - floatValue;
                view.setAlpha(f4);
                float f5 = (f4 * 0.5f) + 0.5f;
                view.setScaleX(f5);
                view.setScaleY(f5);
                return;
            case 4:
                pm4 pm4Var = (pm4) obj;
                pm4Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pm4Var.i();
                return;
            case 5:
                qm4 qm4Var = (qm4) obj;
                qm4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qm4Var.invalidate();
                return;
            case 6:
                ((wn4) obj).o.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 7:
                ((gw4) obj).h1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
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
                rd5 rd5Var = (rd5) obj;
                pd5 pd5Var = rd5Var.a;
                if (!rd5Var.H) {
                    float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    rd5Var.d0 = floatValue2;
                    rd5Var.W.setPinnedProgress(floatValue2);
                    pd5Var.setScaleX(1.0f - (rd5Var.d0 * 0.6f));
                    pd5Var.setScaleY(1.0f - (rd5Var.d0 * 0.6f));
                    if (rd5Var.Y) {
                        rd5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                zd5 zd5Var = (zd5) obj;
                zd5Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zd5Var.d();
                return;
            case 13:
                ag5 ag5Var = (ag5) obj;
                ne0 ne0Var = ag5Var.a;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (ag5Var.I) {
                    f = 1.0f - (0.18f * floatValue3);
                } else {
                    f = 0.82f + (0.18f * floatValue3);
                }
                ne0Var.setScaleX(f);
                ne0Var.setScaleY(f);
                if (!ag5Var.I) {
                    floatValue3 = 1.0f - floatValue3;
                }
                ag5Var.J = floatValue3;
                ag5Var.invalidate();
                return;
            case 14:
                kj5 kj5Var = (kj5) obj;
                kj5Var.A0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                kj5Var.invalidate();
                return;
            case 15:
                zq5 zq5Var = (zq5) obj;
                zq5Var.getClass();
                zq5Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 16:
                mw5 mw5Var = (mw5) obj;
                mw5Var.X1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mw5Var.b.invalidate();
                return;
            case 17:
                mw5 mw5Var2 = ((lw5) obj).e;
                mw5Var2.a2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                mw5Var2.b.invalidate();
                return;
            case 18:
                hx5 hx5Var = (hx5) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dx5 dx5Var = hx5Var.C;
                if (dx5Var != null) {
                    dx5Var.setProgress(floatValue4);
                }
                hx5Var.y(floatValue4);
                return;
            case 19:
                ((dx5) obj).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 20:
                pz5 pz5Var = (pz5) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pz5Var.s = floatValue5;
                pz5Var.d(floatValue5);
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
                l98 l98Var = (l98) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l98Var.c.setAlpha(floatValue7);
                l98Var.a.setAlpha(gl.S1(0.0f, 0.5f, floatValue7));
                l98Var.invalidate();
                return;
            case 24:
                ((uc6) obj).invalidate();
                return;
            case 25:
                nc6 nc6Var = (nc6) obj;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Drawable drawable = nc6Var.e;
                if (drawable != null) {
                    drawable.setAlpha((int) (gl.S1(nc6Var.f, 1.0f, floatValue8) * 255.0f));
                    nc6Var.h.invalidate();
                    return;
                }
                return;
            case 26:
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nc6 nc6Var2 = (nc6) ((fd5) obj).b;
                Drawable drawable2 = nc6Var2.e;
                if (drawable2 != null) {
                    drawable2.setAlpha((int) (gl.S1(1.0f, nc6Var2.f, floatValue9) * 255.0f));
                    nc6Var2.h.invalidate();
                    return;
                }
                return;
            case 27:
                ((ag6) obj).v0();
                return;
            case 28:
                ((tg8) obj).L.f0.invalidate();
                return;
            default:
                ((ym7) obj).invalidate();
                return;
        }
    }

    public ch4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
