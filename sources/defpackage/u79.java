package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import android.view.animation.AnimationUtils;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
import org.telegram.messenger.Utilities;
public final class u79 implements Consumer {
    public final a89 a;
    public final h79 b;
    public final l79 c;

    public u79(a89 a89Var, h79 h79Var, l79 l79Var) {
        this.a = a89Var;
        this.b = h79Var;
        this.c = l79Var;
    }

    @Override
    public final void accept(Object obj) {
        int[] iArr;
        float f;
        boolean z;
        float f2;
        float f3;
        float f4;
        float max;
        RectF rectF;
        float f5;
        float f6;
        float f7;
        Paint paint;
        float f8;
        int[] iArr2;
        Paint paint2;
        int[] iArr3;
        int[] iArr4;
        boolean z2;
        float f9;
        Canvas canvas;
        float f10;
        float f11;
        float f12;
        Canvas canvas2;
        float f13;
        float f14;
        float f15;
        h79 h79Var;
        float max2;
        Canvas canvas3 = (Canvas) obj;
        a89 a89Var = this.a;
        float[] fArr = a89Var.T;
        int[] iArr5 = a89Var.V;
        int[] iArr6 = a89Var.U;
        RectF rectF2 = a89Var.S;
        RectF rectF3 = a89Var.i0;
        Paint paint3 = a89Var.P;
        Paint paint4 = a89Var.K;
        int[] iArr7 = a89Var.N;
        Paint paint5 = a89Var.h0;
        int[] iArr8 = a89Var.M;
        Paint paint6 = a89Var.R;
        Matrix matrix = a89Var.Q;
        h79 h79Var2 = this.b;
        if (h79Var2.isVerticalScrollBarEnabled()) {
            h79Var2.setVerticalScrollBarEnabled(false);
        }
        if (!a89Var.f0) {
            iArr = iArr5;
            y79 y79Var = a89Var.h;
            if (y79Var != null) {
                a89Var.f0 = true;
                a89.a0(y79Var);
            }
        } else {
            iArr = iArr5;
        }
        if (a89Var.h != null && !Float.isNaN(a89Var.L)) {
            o89 o89Var = a89Var.d;
            if (o89Var != null) {
                if (o89Var.h1 < 0.5f) {
                    f = (-Utilities.l(((float) (AnimationUtils.currentAnimationTimeMillis() - o89Var.e6)) / 150.0f)) - 1.0E-4f;
                } else if (!o89Var.f6) {
                    f = 0.0f;
                } else {
                    f = Utilities.l(((float) (AnimationUtils.currentAnimationTimeMillis() - o89Var.d6)) / 470.0f);
                }
            } else {
                f = 1.0f;
            }
            o89 o89Var2 = a89Var.d;
            if (o89Var2 != null && o89Var2.h1 > 0.5f) {
                z = true;
            } else {
                z = false;
            }
            if (o89Var2 != null) {
                f2 = Utilities.l(o89Var2.g1);
            } else {
                f2 = 1.0f;
            }
            float f16 = 1.0f - f2;
            boolean z3 = z;
            float h = nq1.h(f16, f16, f16, 1.0f);
            if (z3) {
                f3 = a89Var.d.V0();
            } else {
                f3 = -1.0f;
            }
            int i = (f3 > 0.0f ? 1 : (f3 == 0.0f ? 0 : -1));
            if (i >= 0) {
                float f17 = 1.0f - f3;
                max = ((1.0f - ((f17 * f17) * f17)) * 0.25f) + 0.75f;
                f4 = f3;
            } else if (f2 >= 0.999f) {
                f4 = f3;
                max = 1.0f;
            } else {
                f4 = f3;
                max = Math.max(h79Var2.getScaleX(), (0.25f * h) + 0.75f);
            }
            if (z3) {
                rectF = rectF2;
                f5 = 1.0f;
                f6 = Math.min(1.0f, f2 / 0.55f);
            } else {
                rectF = rectF2;
                f5 = 1.0f;
                f6 = 1.0f;
            }
            if (i >= 0 && f4 < f5) {
                f7 = f5;
                a89Var.d.invalidate();
            } else {
                f7 = f5;
            }
            if (max < f7) {
                h79Var2.postInvalidateOnAnimation();
            }
            if (h79Var2.getScaleX() != max) {
                View view = h79Var2;
                float f18 = 0.0f;
                while (true) {
                    paint = paint5;
                    if (view == null || view == a89Var.h || !(view.getParent() instanceof View)) {
                        break;
                    }
                    f18 += view.getTop();
                    view = (View) view.getParent();
                    paint5 = paint;
                }
                if (Float.isNaN(a89Var.L)) {
                    max2 = h79Var2.getHeight();
                } else {
                    max2 = Math.max(0.0f, Math.min(h79Var2.getHeight(), a89Var.L - f18));
                }
                h79Var2.setPivotX(h79Var2.getWidth() / 2.0f);
                h79Var2.setPivotY(max2);
                h79Var2.setScaleX(max);
                h79Var2.setScaleY(max);
            } else {
                paint = paint5;
            }
            if (h79Var2.getAlpha() != f6) {
                h79Var2.setAlpha(f6);
            }
            h79Var2.getLocationOnScreen(iArr8);
            a89Var.h.getLocationOnScreen(iArr7);
            float f19 = iArr8[1] - iArr7[1];
            if (h79Var2.getScaleY() > 0.01f) {
                f8 = h79Var2.getScaleY();
            } else {
                f8 = 1.0f;
            }
            float width = h79Var2.getWidth();
            if (a89Var.W == null) {
                LinearGradient j0 = a89.j0(false);
                a89Var.W = j0;
                paint4.setShader(j0);
                iArr2 = iArr7;
                PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
                paint4.setXfermode(new PorterDuffXfermode(mode));
                LinearGradient j02 = a89.j0(true);
                a89Var.O = j02;
                paint3.setShader(j02);
                paint3.setXfermode(new PorterDuffXfermode(mode));
                paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            } else {
                iArr2 = iArr7;
            }
            l79 l79Var = this.c;
            l79Var.getLocationOnScreen(iArr8);
            float f20 = iArr8[1] - iArr2[1];
            float f21 = (f20 - f19) / f8;
            float M = ((bm.M(12.0f) + l79Var.getHeight()) / f8) + f21;
            a14 a14Var = a89Var.y;
            if (a14Var != null) {
                float height = (f20 + l79Var.getHeight()) - a89Var.d0;
                paint2 = paint3;
                if (a14Var.L != height) {
                    a14Var.L = height;
                    a14Var.invalidate();
                }
            } else {
                paint2 = paint3;
            }
            l79Var.getLocationOnScreen(a89Var.j0);
            h79Var2.getLocationOnScreen(a89Var.k0);
            float scaleX = (iArr3[0] - iArr4[0]) / h79Var2.getScaleX();
            float f22 = f8;
            rectF3.set((a89Var.b0 / f8) + scaleX, (a89Var.c0 / f8) + f21, ((l79Var.getWidth() - a89Var.b0) / f8) + scaleX, ((l79Var.getHeight() - a89Var.d0) / f22) + f21);
            paint6.setAlpha(255);
            canvas3.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint6);
            matrix.setScale(1.0f, M - f21);
            matrix.postTranslate(0.0f, f21);
            a89Var.O.setLocalMatrix(matrix);
            Canvas canvas4 = canvas3;
            canvas4.drawRect(0.0f, Math.min(f21, (-f19) / f22), width, M, paint2);
            float M2 = bm.M(10.0f);
            float f23 = ((a89Var.L - f19) - M2) / f22;
            float f24 = M2 / f22;
            matrix.setScale(1.0f, f24);
            matrix.postTranslate(0.0f, f23);
            a89Var.W.setLocalMatrix(matrix);
            canvas4.drawRect(0.0f, f23, width, Math.max(f24 + f23, bm.M(200.0f) + h79Var2.getHeight()), paint4);
            if (f < 1.0f && !z3) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z3) {
                f9 = f2;
            } else {
                f9 = f;
            }
            o89 o89Var3 = a89Var.d;
            float f25 = 90.0f;
            if (o89Var3 != null) {
                a89Var.e0 = a89Var.r - (o89Var3.H0() - bm.M(8.0f));
                float translationY = l79Var.getTranslationY();
                float f26 = a89Var.e0;
                if (translationY != f26) {
                    l79Var.setTranslationY(f26);
                    l79Var.invalidate();
                }
                if (f9 < 1.0f) {
                    if (f9 >= 0.0f) {
                        float max3 = Math.max(0.0f, Math.min(1.0f, f9));
                        float f27 = 1.0f - max3;
                        f14 = Math.min(1.0f, max3 / 0.35f);
                        f15 = ((1.0f - ((f27 * f27) * f27)) * 0.15f) + 0.85f;
                    } else {
                        float max4 = Math.max(0.0f, Math.min(1.0f, ((-f9) * 150.0f) / 90.0f));
                        f15 = nq1.h(max4, 0.15f, max4, 1.0f);
                        f14 = 1.0f - max4;
                    }
                } else {
                    f14 = 1.0f;
                    f15 = 1.0f;
                }
                if (l79Var.getScaleX() != f15) {
                    l79Var.setPivotX(l79Var.getWidth() / 2.0f);
                    l79Var.setPivotY(l79Var.getHeight() / 2.0f);
                    l79Var.setScaleX(f15);
                    l79Var.setScaleY(f15);
                    l79Var.invalidate();
                }
                if (l79Var.getAlpha() != f14) {
                    l79Var.setAlpha(f14);
                }
                if ((f15 != 1.0f || f14 != 1.0f) && (h79Var = a89Var.a0) != null) {
                    h79Var.postInvalidateOnAnimation();
                }
            }
            float max5 = Math.max(0.0f, -f19);
            float f28 = a89Var.L - f19;
            int i2 = 0;
            float f29 = 0.0f;
            while (true) {
                float f30 = f25;
                if (i2 >= h79Var2.getChildCount()) {
                    break;
                }
                View childAt = h79Var2.getChildAt(i2);
                if (!(childAt instanceof g79)) {
                    canvas2 = canvas4;
                } else {
                    g79 g79Var = (g79) childAt;
                    if (f29 == 0.0f) {
                        f29 = childAt.getHeight();
                    }
                    if (z2 && f29 > 0.0f) {
                        float B = lu2.B(f28, max5, f29, 1.0f);
                        float height2 = (childAt.getHeight() / 2.0f) + childAt.getTop();
                        if (f >= 0.0f) {
                            canvas2 = canvas4;
                            f13 = (o89.S(Math.max(0.0f, Math.min(1.0f, ((f * 470.0f) - (Math.max(0.0f, ((f28 - height2) / f29) - 0.5f) * Math.min(45.0f, 250.0f / B))) / 220.0f)), 1.2f) * 0.5f) + 0.5f;
                        } else {
                            canvas2 = canvas4;
                            float max6 = Math.max(0.0f, Math.min(1.0f, (((-f) * 150.0f) - (Math.max(0.0f, ((height2 - max5) / f29) - 0.5f) * Math.min(25.0f, 60.0f / Math.max(1.0f, B - 1.0f)))) / f30));
                            f13 = nq1.h(max6, 0.4f, max6, 1.0f);
                        }
                    } else {
                        canvas2 = canvas4;
                        f13 = 1.0f;
                    }
                    if (g79Var.r != f13) {
                        g79Var.r = f13;
                        g79Var.invalidate();
                    }
                }
                i2++;
                f25 = f30;
                canvas4 = canvas2;
            }
            Canvas canvas5 = canvas4;
            if (z2 && f29 > 0.0f) {
                float B2 = lu2.B(f28, max5, f29, 1.0f);
                if (a89Var.g0 == null) {
                    a89Var.g0 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, 0, -16777216, Shader.TileMode.CLAMP);
                }
                if (f >= 0.0f) {
                    f10 = 1.0f;
                    matrix.setScale(1.0f, f29);
                    matrix.postTranslate(0.0f, (f28 - (Math.max(-1.0f, ((f * 470.0f) - 38.5f) / Math.min(45.0f, 250.0f / B2)) * f29)) - (f29 / 2.0f));
                } else {
                    f10 = 1.0f;
                    matrix.setScale(1.0f, f29);
                    matrix.postTranslate(0.0f, ((Math.max(-1.0f, (((-f) * 150.0f) - 76.5f) / Math.min(25.0f, 60.0f / Math.max(1.0f, B2 - 1.0f))) * f29) + max5) - (f29 / 2.0f));
                }
                a89Var.g0.setLocalMatrix(matrix);
                Paint paint7 = paint;
                paint7.setShader(a89Var.g0);
                if (paint7.getXfermode() == null) {
                    paint7.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
                }
                canvas = canvas5;
                canvas.drawRect(0.0f, 0.0f, width, h79Var2.getHeight(), paint7);
                h79Var2.invalidate();
            } else {
                canvas = canvas5;
                f10 = 1.0f;
            }
            a14 a14Var2 = a89Var.y;
            if (a14Var2 != null) {
                RectF rectF4 = a14Var2.G;
                if (a14Var2.y > 0.003f && !rectF4.isEmpty()) {
                    RectF rectF5 = rectF;
                    rectF5.set(rectF4);
                    fArr[0] = rectF4.height() / 2.0f;
                    fArr[1] = a14Var2.E;
                    a89Var.y.getLocationOnScreen(iArr6);
                    int[] iArr9 = iArr;
                    h79Var2.getLocationOnScreen(iArr9);
                    if (h79Var2.getScaleX() > 0.01f) {
                        f11 = h79Var2.getScaleX();
                    } else {
                        f11 = f10;
                    }
                    if (h79Var2.getScaleY() > 0.01f) {
                        f12 = h79Var2.getScaleY();
                    } else {
                        f12 = f10;
                    }
                    float f31 = iArr6[0] - iArr9[0];
                    float f32 = iArr6[1] - iArr9[1];
                    rectF5.set((rectF5.left + f31) / f11, (rectF5.top + f32) / f12, (rectF5.right + f31) / f11, (rectF5.bottom + f32) / f12);
                    fArr[0] = fArr[0] / f12;
                    paint6.setAlpha((int) (fArr[1] * 255.0f));
                    float f33 = fArr[0];
                    canvas.drawRoundRect(rectF5, f33, f33, paint6);
                }
            }
        }
    }

    public final Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
