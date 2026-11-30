package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class gi4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public gi4(jw5 jw5Var, RectF rectF) {
        this.a = (byte) 15;
        this.b = jw5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        float f2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ii4 ii4Var = (ii4) obj;
                ii4Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ImageView imageView = ii4Var.c;
                imageView.setAlpha(floatValue);
                float f3 = (floatValue * 0.5f) + 0.5f;
                imageView.setScaleX(f3);
                imageView.setScaleY(f3);
                View view = ii4Var.f;
                float f4 = 1.0f - floatValue;
                view.setAlpha(f4);
                float f5 = (f4 * 0.5f) + 0.5f;
                view.setScaleX(f5);
                view.setScaleY(f5);
                return;
            case 1:
                sl4 sl4Var = (sl4) obj;
                sl4Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sl4Var.i();
                return;
            case 2:
                tl4 tl4Var = (tl4) obj;
                tl4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tl4Var.invalidate();
                return;
            case 3:
                ((zm4) obj).o.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                ((kv4) obj).l1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 5:
                lb5 lb5Var = (lb5) obj;
                lb5Var.O2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lb5Var.K1(true);
                lb5Var.o1.invalidate();
                lb5Var.J1.invalidate();
                return;
            case 6:
                ya5 ya5Var = (ya5) obj;
                ya5Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ya5Var.a.invalidate();
                return;
            case 7:
                bb5 bb5Var = (bb5) obj;
                bb5Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lb5 lb5Var2 = bb5Var.L;
                lb5Var2.J1.invalidate();
                lb5Var2.T3.invalidate();
                lb5Var2.b.invalidate();
                lb5Var2.G1();
                return;
            case 8:
                tc5 tc5Var = (tc5) obj;
                rc5 rc5Var = tc5Var.a;
                if (!tc5Var.H) {
                    float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    tc5Var.d0 = floatValue2;
                    tc5Var.W.setPinnedProgress(floatValue2);
                    rc5Var.setScaleX(1.0f - (tc5Var.d0 * 0.6f));
                    rc5Var.setScaleY(1.0f - (tc5Var.d0 * 0.6f));
                    if (tc5Var.Y) {
                        tc5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                bd5 bd5Var = (bd5) obj;
                bd5Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bd5Var.d();
                return;
            case 10:
                df5 df5Var = (df5) obj;
                de0 de0Var = df5Var.a;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (df5Var.I) {
                    f = 1.0f - (0.18f * floatValue3);
                } else {
                    f = 0.82f + (0.18f * floatValue3);
                }
                de0Var.setScaleX(f);
                de0Var.setScaleY(f);
                if (!df5Var.I) {
                    floatValue3 = 1.0f - floatValue3;
                }
                df5Var.J = floatValue3;
                df5Var.invalidate();
                return;
            case 11:
                ni5 ni5Var = (ni5) obj;
                ni5Var.A0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                ni5Var.invalidate();
                return;
            case 12:
                dq5 dq5Var = (dq5) obj;
                dq5Var.getClass();
                dq5Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 13:
                ov5 ov5Var = (ov5) obj;
                ov5Var.b2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ov5Var.b.invalidate();
                return;
            case 14:
                ov5 ov5Var2 = ((nv5) obj).e;
                ov5Var2.e2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ov5Var2.b.invalidate();
                return;
            case 15:
                jw5 jw5Var = (jw5) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fw5 fw5Var = jw5Var.C;
                if (fw5Var != null) {
                    fw5Var.setProgress(floatValue4);
                }
                jw5Var.y(floatValue4);
                return;
            case 16:
                ((fw5) obj).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 17:
                ry5 ry5Var = (ry5) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ry5Var.s = floatValue5;
                ry5Var.d(floatValue5);
                return;
            case 18:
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
            case 19:
                bb6 bb6Var = (bb6) obj;
                bb6Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bb6Var.invalidateSelf();
                return;
            case 20:
                h88 h88Var = (h88) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h88Var.c.setAlpha(floatValue7);
                h88Var.a.setAlpha(hl.S1(0.0f, 0.5f, floatValue7));
                h88Var.invalidate();
                return;
            case 21:
                ((xb6) obj).invalidate();
                return;
            case 22:
                qb6 qb6Var = (qb6) obj;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Drawable drawable = qb6Var.e;
                if (drawable != null) {
                    drawable.setAlpha((int) (hl.S1(qb6Var.f, 1.0f, floatValue8) * 255.0f));
                    qb6Var.h.invalidate();
                    return;
                }
                return;
            case 23:
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qb6 qb6Var2 = (qb6) ((cf5) obj).b;
                Drawable drawable2 = qb6Var2.e;
                if (drawable2 != null) {
                    drawable2.setAlpha((int) (hl.S1(1.0f, qb6Var2.f, floatValue9) * 255.0f));
                    qb6Var2.h.invalidate();
                    return;
                }
                return;
            case 24:
                ((df6) obj).u0();
                return;
            case 25:
                ((of8) obj).L.f0.invalidate();
                return;
            case 26:
                ((yl7) obj).invalidate();
                return;
            case 27:
                tr7 tr7Var = (tr7) obj;
                tr7Var.f = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                tr7Var.invalidate();
                return;
            case 28:
                ey7 ey7Var = (ey7) obj;
                ey7Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ey7Var.invalidate();
                return;
            default:
                ty7 ty7Var = (ty7) obj;
                ty7Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ty7Var.invalidate();
                return;
        }
    }

    public gi4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
