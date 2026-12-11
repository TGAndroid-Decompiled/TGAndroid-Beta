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
public final class k79 implements Consumer {
    public final r79 a;
    public final x69 b;
    public final b79 c;

    public k79(r79 r79Var, x69 x69Var, b79 b79Var) {
        this.a = r79Var;
        this.b = x69Var;
        this.c = b79Var;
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
        x69 x69Var;
        float max2;
        Canvas canvas3 = (Canvas) obj;
        r79 r79Var = this.a;
        float[] fArr = r79Var.T;
        int[] iArr5 = r79Var.V;
        int[] iArr6 = r79Var.U;
        RectF rectF2 = r79Var.S;
        RectF rectF3 = r79Var.i0;
        Paint paint3 = r79Var.P;
        Paint paint4 = r79Var.K;
        int[] iArr7 = r79Var.N;
        Paint paint5 = r79Var.h0;
        int[] iArr8 = r79Var.M;
        Paint paint6 = r79Var.R;
        Matrix matrix = r79Var.Q;
        x69 x69Var2 = this.b;
        if (x69Var2.isVerticalScrollBarEnabled()) {
            x69Var2.setVerticalScrollBarEnabled(false);
        }
        if (!r79Var.f0) {
            iArr = iArr5;
            o79 o79Var = r79Var.h;
            if (o79Var != null) {
                r79Var.f0 = true;
                r79.b0(o79Var);
            }
        } else {
            iArr = iArr5;
        }
        if (r79Var.h != null && !Float.isNaN(r79Var.L)) {
            f89 f89Var = r79Var.d;
            if (f89Var != null) {
                if (f89Var.h1 < 0.5f) {
                    f = (-Utilities.l(((float) (AnimationUtils.currentAnimationTimeMillis() - f89Var.e6)) / 150.0f)) - 1.0E-4f;
                } else if (!f89Var.f6) {
                    f = 0.0f;
                } else {
                    f = Utilities.l(((float) (AnimationUtils.currentAnimationTimeMillis() - f89Var.d6)) / 470.0f);
                }
            } else {
                f = 1.0f;
            }
            f89 f89Var2 = r79Var.d;
            if (f89Var2 != null && f89Var2.h1 > 0.5f) {
                z = true;
            } else {
                z = false;
            }
            if (f89Var2 != null) {
                f2 = Utilities.l(f89Var2.g1);
            } else {
                f2 = 1.0f;
            }
            float f16 = 1.0f - f2;
            boolean z3 = z;
            float h = kq1.h(f16, f16, f16, 1.0f);
            if (z3) {
                f3 = r79Var.d.V0();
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
                max = Math.max(x69Var2.getScaleX(), (0.25f * h) + 0.75f);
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
                r79Var.d.invalidate();
            } else {
                f7 = f5;
            }
            if (max < f7) {
                x69Var2.postInvalidateOnAnimation();
            }
            if (x69Var2.getScaleX() != max) {
                View view = x69Var2;
                float f18 = 0.0f;
                while (true) {
                    paint = paint5;
                    if (view == null || view == r79Var.h || !(view.getParent() instanceof View)) {
                        break;
                    }
                    f18 += view.getTop();
                    view = (View) view.getParent();
                    paint5 = paint;
                }
                if (Float.isNaN(r79Var.L)) {
                    max2 = x69Var2.getHeight();
                } else {
                    max2 = Math.max(0.0f, Math.min(x69Var2.getHeight(), r79Var.L - f18));
                }
                x69Var2.setPivotX(x69Var2.getWidth() / 2.0f);
                x69Var2.setPivotY(max2);
                x69Var2.setScaleX(max);
                x69Var2.setScaleY(max);
            } else {
                paint = paint5;
            }
            if (x69Var2.getAlpha() != f6) {
                x69Var2.setAlpha(f6);
            }
            x69Var2.getLocationOnScreen(iArr8);
            r79Var.h.getLocationOnScreen(iArr7);
            float f19 = iArr8[1] - iArr7[1];
            if (x69Var2.getScaleY() > 0.01f) {
                f8 = x69Var2.getScaleY();
            } else {
                f8 = 1.0f;
            }
            float width = x69Var2.getWidth();
            if (r79Var.W == null) {
                LinearGradient k0 = r79.k0(false);
                r79Var.W = k0;
                paint4.setShader(k0);
                iArr2 = iArr7;
                PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
                paint4.setXfermode(new PorterDuffXfermode(mode));
                LinearGradient k02 = r79.k0(true);
                r79Var.O = k02;
                paint3.setShader(k02);
                paint3.setXfermode(new PorterDuffXfermode(mode));
                paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            } else {
                iArr2 = iArr7;
            }
            b79 b79Var = this.c;
            b79Var.getLocationOnScreen(iArr8);
            float f20 = iArr8[1] - iArr2[1];
            float f21 = (f20 - f19) / f8;
            float M = ((am.M(12.0f) + b79Var.getHeight()) / f8) + f21;
            y04 y04Var = r79Var.y;
            if (y04Var != null) {
                float height = (f20 + b79Var.getHeight()) - r79Var.d0;
                paint2 = paint3;
                if (y04Var.L != height) {
                    y04Var.L = height;
                    y04Var.invalidate();
                }
            } else {
                paint2 = paint3;
            }
            b79Var.getLocationOnScreen(r79Var.j0);
            x69Var2.getLocationOnScreen(r79Var.k0);
            float scaleX = (iArr3[0] - iArr4[0]) / x69Var2.getScaleX();
            float f22 = f8;
            rectF3.set((r79Var.b0 / f8) + scaleX, (r79Var.c0 / f8) + f21, ((b79Var.getWidth() - r79Var.b0) / f8) + scaleX, ((b79Var.getHeight() - r79Var.d0) / f22) + f21);
            paint6.setAlpha(255);
            canvas3.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint6);
            matrix.setScale(1.0f, M - f21);
            matrix.postTranslate(0.0f, f21);
            r79Var.O.setLocalMatrix(matrix);
            Canvas canvas4 = canvas3;
            canvas4.drawRect(0.0f, Math.min(f21, (-f19) / f22), width, M, paint2);
            float M2 = am.M(10.0f);
            float f23 = ((r79Var.L - f19) - M2) / f22;
            float f24 = M2 / f22;
            matrix.setScale(1.0f, f24);
            matrix.postTranslate(0.0f, f23);
            r79Var.W.setLocalMatrix(matrix);
            canvas4.drawRect(0.0f, f23, width, Math.max(f24 + f23, am.M(200.0f) + x69Var2.getHeight()), paint4);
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
            f89 f89Var3 = r79Var.d;
            float f25 = 90.0f;
            if (f89Var3 != null) {
                r79Var.e0 = r79Var.r - (f89Var3.H0() - am.M(8.0f));
                float translationY = b79Var.getTranslationY();
                float f26 = r79Var.e0;
                if (translationY != f26) {
                    b79Var.setTranslationY(f26);
                    b79Var.invalidate();
                }
                if (f9 < 1.0f) {
                    if (f9 >= 0.0f) {
                        float max3 = Math.max(0.0f, Math.min(1.0f, f9));
                        float f27 = 1.0f - max3;
                        f14 = Math.min(1.0f, max3 / 0.35f);
                        f15 = ((1.0f - ((f27 * f27) * f27)) * 0.15f) + 0.85f;
                    } else {
                        float max4 = Math.max(0.0f, Math.min(1.0f, ((-f9) * 150.0f) / 90.0f));
                        f15 = kq1.h(max4, 0.15f, max4, 1.0f);
                        f14 = 1.0f - max4;
                    }
                } else {
                    f14 = 1.0f;
                    f15 = 1.0f;
                }
                if (b79Var.getScaleX() != f15) {
                    b79Var.setPivotX(b79Var.getWidth() / 2.0f);
                    b79Var.setPivotY(b79Var.getHeight() / 2.0f);
                    b79Var.setScaleX(f15);
                    b79Var.setScaleY(f15);
                    b79Var.invalidate();
                }
                if (b79Var.getAlpha() != f14) {
                    b79Var.setAlpha(f14);
                }
                if ((f15 != 1.0f || f14 != 1.0f) && (x69Var = r79Var.a0) != null) {
                    x69Var.postInvalidateOnAnimation();
                }
            }
            float max5 = Math.max(0.0f, -f19);
            float f28 = r79Var.L - f19;
            int i2 = 0;
            float f29 = 0.0f;
            while (true) {
                float f30 = f25;
                if (i2 >= x69Var2.getChildCount()) {
                    break;
                }
                View childAt = x69Var2.getChildAt(i2);
                if (!(childAt instanceof w69)) {
                    canvas2 = canvas4;
                } else {
                    w69 w69Var = (w69) childAt;
                    if (f29 == 0.0f) {
                        f29 = childAt.getHeight();
                    }
                    if (z2 && f29 > 0.0f) {
                        float B = ku2.B(f28, max5, f29, 1.0f);
                        float height2 = (childAt.getHeight() / 2.0f) + childAt.getTop();
                        if (f >= 0.0f) {
                            canvas2 = canvas4;
                            f13 = (f89.S(Math.max(0.0f, Math.min(1.0f, ((f * 470.0f) - (Math.max(0.0f, ((f28 - height2) / f29) - 0.5f) * Math.min(45.0f, 250.0f / B))) / 220.0f)), 1.2f) * 0.5f) + 0.5f;
                        } else {
                            canvas2 = canvas4;
                            float max6 = Math.max(0.0f, Math.min(1.0f, (((-f) * 150.0f) - (Math.max(0.0f, ((height2 - max5) / f29) - 0.5f) * Math.min(25.0f, 60.0f / Math.max(1.0f, B - 1.0f)))) / f30));
                            f13 = kq1.h(max6, 0.4f, max6, 1.0f);
                        }
                    } else {
                        canvas2 = canvas4;
                        f13 = 1.0f;
                    }
                    if (w69Var.r != f13) {
                        w69Var.r = f13;
                        w69Var.invalidate();
                    }
                }
                i2++;
                f25 = f30;
                canvas4 = canvas2;
            }
            Canvas canvas5 = canvas4;
            if (z2 && f29 > 0.0f) {
                float B2 = ku2.B(f28, max5, f29, 1.0f);
                if (r79Var.g0 == null) {
                    r79Var.g0 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, 0, -16777216, Shader.TileMode.CLAMP);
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
                r79Var.g0.setLocalMatrix(matrix);
                Paint paint7 = paint;
                paint7.setShader(r79Var.g0);
                if (paint7.getXfermode() == null) {
                    paint7.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
                }
                canvas = canvas5;
                canvas.drawRect(0.0f, 0.0f, width, x69Var2.getHeight(), paint7);
                x69Var2.invalidate();
            } else {
                canvas = canvas5;
                f10 = 1.0f;
            }
            y04 y04Var2 = r79Var.y;
            if (y04Var2 != null) {
                RectF rectF4 = y04Var2.G;
                if (y04Var2.y > 0.003f && !rectF4.isEmpty()) {
                    RectF rectF5 = rectF;
                    rectF5.set(rectF4);
                    fArr[0] = rectF4.height() / 2.0f;
                    fArr[1] = y04Var2.E;
                    r79Var.y.getLocationOnScreen(iArr6);
                    int[] iArr9 = iArr;
                    x69Var2.getLocationOnScreen(iArr9);
                    if (x69Var2.getScaleX() > 0.01f) {
                        f11 = x69Var2.getScaleX();
                    } else {
                        f11 = f10;
                    }
                    if (x69Var2.getScaleY() > 0.01f) {
                        f12 = x69Var2.getScaleY();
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
