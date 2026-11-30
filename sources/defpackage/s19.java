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
public final class s19 implements Consumer {
    public final z19 a;
    public final f19 b;
    public final j19 c;

    public s19(z19 z19Var, f19 f19Var, j19 j19Var) {
        this.a = z19Var;
        this.b = f19Var;
        this.c = j19Var;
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
        f19 f19Var;
        float max2;
        Canvas canvas3 = (Canvas) obj;
        z19 z19Var = this.a;
        float[] fArr = z19Var.T;
        int[] iArr5 = z19Var.V;
        int[] iArr6 = z19Var.U;
        RectF rectF2 = z19Var.S;
        RectF rectF3 = z19Var.i0;
        Paint paint3 = z19Var.P;
        Paint paint4 = z19Var.K;
        int[] iArr7 = z19Var.N;
        Paint paint5 = z19Var.h0;
        int[] iArr8 = z19Var.M;
        Paint paint6 = z19Var.R;
        Matrix matrix = z19Var.Q;
        f19 f19Var2 = this.b;
        if (f19Var2.isVerticalScrollBarEnabled()) {
            f19Var2.setVerticalScrollBarEnabled(false);
        }
        if (!z19Var.f0) {
            iArr = iArr5;
            x19 x19Var = z19Var.h;
            if (x19Var != null) {
                z19Var.f0 = true;
                z19.Y(x19Var);
            }
        } else {
            iArr = iArr5;
        }
        if (z19Var.h != null && !Float.isNaN(z19Var.L)) {
            n29 n29Var = z19Var.d;
            if (n29Var != null) {
                if (n29Var.h1 < 0.5f) {
                    f = (-Utilities.l(((float) (AnimationUtils.currentAnimationTimeMillis() - n29Var.e6)) / 150.0f)) - 1.0E-4f;
                } else if (!n29Var.f6) {
                    f = 0.0f;
                } else {
                    f = Utilities.l(((float) (AnimationUtils.currentAnimationTimeMillis() - n29Var.d6)) / 470.0f);
                }
            } else {
                f = 1.0f;
            }
            n29 n29Var2 = z19Var.d;
            if (n29Var2 != null && n29Var2.h1 > 0.5f) {
                z = true;
            } else {
                z = false;
            }
            if (n29Var2 != null) {
                f2 = Utilities.l(n29Var2.g1);
            } else {
                f2 = 1.0f;
            }
            float f16 = 1.0f - f2;
            boolean z3 = z;
            float v = dp1.v(f16, f16, f16, 1.0f);
            if (z3) {
                f3 = z19Var.d.V0();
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
                max = Math.max(f19Var2.getScaleX(), (0.25f * v) + 0.75f);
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
                z19Var.d.invalidate();
            } else {
                f7 = f5;
            }
            if (max < f7) {
                f19Var2.postInvalidateOnAnimation();
            }
            if (f19Var2.getScaleX() != max) {
                View view = f19Var2;
                float f18 = 0.0f;
                while (true) {
                    paint = paint5;
                    if (view == null || view == z19Var.h || !(view.getParent() instanceof View)) {
                        break;
                    }
                    f18 += view.getTop();
                    view = (View) view.getParent();
                    paint5 = paint;
                }
                if (Float.isNaN(z19Var.L)) {
                    max2 = f19Var2.getHeight();
                } else {
                    max2 = Math.max(0.0f, Math.min(f19Var2.getHeight(), z19Var.L - f18));
                }
                f19Var2.setPivotX(f19Var2.getWidth() / 2.0f);
                f19Var2.setPivotY(max2);
                f19Var2.setScaleX(max);
                f19Var2.setScaleY(max);
            } else {
                paint = paint5;
            }
            if (f19Var2.getAlpha() != f6) {
                f19Var2.setAlpha(f6);
            }
            f19Var2.getLocationOnScreen(iArr8);
            z19Var.h.getLocationOnScreen(iArr7);
            float f19 = iArr8[1] - iArr7[1];
            if (f19Var2.getScaleY() > 0.01f) {
                f8 = f19Var2.getScaleY();
            } else {
                f8 = 1.0f;
            }
            float width = f19Var2.getWidth();
            if (z19Var.W == null) {
                LinearGradient h0 = z19.h0(false);
                z19Var.W = h0;
                paint4.setShader(h0);
                iArr2 = iArr7;
                PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
                paint4.setXfermode(new PorterDuffXfermode(mode));
                LinearGradient h02 = z19.h0(true);
                z19Var.O = h02;
                paint3.setShader(h02);
                paint3.setXfermode(new PorterDuffXfermode(mode));
                paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            } else {
                iArr2 = iArr7;
            }
            j19 j19Var = this.c;
            j19Var.getLocationOnScreen(iArr8);
            float f20 = iArr8[1] - iArr2[1];
            float f21 = (f20 - f19) / f8;
            float M = ((gl.M(12.0f) + j19Var.getHeight()) / f8) + f21;
            wy3 wy3Var = z19Var.y;
            if (wy3Var != null) {
                float height = (f20 + j19Var.getHeight()) - z19Var.d0;
                paint2 = paint3;
                if (wy3Var.L != height) {
                    wy3Var.L = height;
                    wy3Var.invalidate();
                }
            } else {
                paint2 = paint3;
            }
            j19Var.getLocationOnScreen(z19Var.j0);
            f19Var2.getLocationOnScreen(z19Var.k0);
            float scaleX = (iArr3[0] - iArr4[0]) / f19Var2.getScaleX();
            float f22 = f8;
            rectF3.set((z19Var.b0 / f8) + scaleX, (z19Var.c0 / f8) + f21, ((j19Var.getWidth() - z19Var.b0) / f8) + scaleX, ((j19Var.getHeight() - z19Var.d0) / f22) + f21);
            paint6.setAlpha(255);
            canvas3.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint6);
            matrix.setScale(1.0f, M - f21);
            matrix.postTranslate(0.0f, f21);
            z19Var.O.setLocalMatrix(matrix);
            Canvas canvas4 = canvas3;
            canvas4.drawRect(0.0f, Math.min(f21, (-f19) / f22), width, M, paint2);
            float M2 = gl.M(10.0f);
            float f23 = ((z19Var.L - f19) - M2) / f22;
            float f24 = M2 / f22;
            matrix.setScale(1.0f, f24);
            matrix.postTranslate(0.0f, f23);
            z19Var.W.setLocalMatrix(matrix);
            canvas4.drawRect(0.0f, f23, width, Math.max(f24 + f23, gl.M(200.0f) + f19Var2.getHeight()), paint4);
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
            n29 n29Var3 = z19Var.d;
            float f25 = 90.0f;
            if (n29Var3 != null) {
                z19Var.e0 = z19Var.r - (n29Var3.H0() - gl.M(8.0f));
                float translationY = j19Var.getTranslationY();
                float f26 = z19Var.e0;
                if (translationY != f26) {
                    j19Var.setTranslationY(f26);
                    j19Var.invalidate();
                }
                if (f9 < 1.0f) {
                    if (f9 >= 0.0f) {
                        float max3 = Math.max(0.0f, Math.min(1.0f, f9));
                        float f27 = 1.0f - max3;
                        f14 = Math.min(1.0f, max3 / 0.35f);
                        f15 = ((1.0f - ((f27 * f27) * f27)) * 0.15f) + 0.85f;
                    } else {
                        float max4 = Math.max(0.0f, Math.min(1.0f, ((-f9) * 150.0f) / 90.0f));
                        f15 = dp1.v(max4, 0.15f, max4, 1.0f);
                        f14 = 1.0f - max4;
                    }
                } else {
                    f14 = 1.0f;
                    f15 = 1.0f;
                }
                if (j19Var.getScaleX() != f15) {
                    j19Var.setPivotX(j19Var.getWidth() / 2.0f);
                    j19Var.setPivotY(j19Var.getHeight() / 2.0f);
                    j19Var.setScaleX(f15);
                    j19Var.setScaleY(f15);
                    j19Var.invalidate();
                }
                if (j19Var.getAlpha() != f14) {
                    j19Var.setAlpha(f14);
                }
                if ((f15 != 1.0f || f14 != 1.0f) && (f19Var = z19Var.a0) != null) {
                    f19Var.postInvalidateOnAnimation();
                }
            }
            float max5 = Math.max(0.0f, -f19);
            float f28 = z19Var.L - f19;
            int i2 = 0;
            float f29 = 0.0f;
            while (true) {
                float f30 = f25;
                if (i2 >= f19Var2.getChildCount()) {
                    break;
                }
                View childAt = f19Var2.getChildAt(i2);
                if (!(childAt instanceof e19)) {
                    canvas2 = canvas4;
                } else {
                    e19 e19Var = (e19) childAt;
                    if (f29 == 0.0f) {
                        f29 = childAt.getHeight();
                    }
                    if (z2 && f29 > 0.0f) {
                        float f31 = dp1.f(f28, max5, f29, 1.0f);
                        float height2 = (childAt.getHeight() / 2.0f) + childAt.getTop();
                        if (f >= 0.0f) {
                            canvas2 = canvas4;
                            f13 = (n29.S(Math.max(0.0f, Math.min(1.0f, ((f * 470.0f) - (Math.max(0.0f, ((f28 - height2) / f29) - 0.5f) * Math.min(45.0f, 250.0f / f31))) / 220.0f)), 1.2f) * 0.5f) + 0.5f;
                        } else {
                            canvas2 = canvas4;
                            float max6 = Math.max(0.0f, Math.min(1.0f, (((-f) * 150.0f) - (Math.max(0.0f, ((height2 - max5) / f29) - 0.5f) * Math.min(25.0f, 60.0f / Math.max(1.0f, f31 - 1.0f)))) / f30));
                            f13 = dp1.v(max6, 0.4f, max6, 1.0f);
                        }
                    } else {
                        canvas2 = canvas4;
                        f13 = 1.0f;
                    }
                    if (e19Var.r != f13) {
                        e19Var.r = f13;
                        e19Var.invalidate();
                    }
                }
                i2++;
                f25 = f30;
                canvas4 = canvas2;
            }
            Canvas canvas5 = canvas4;
            if (z2 && f29 > 0.0f) {
                float f32 = dp1.f(f28, max5, f29, 1.0f);
                if (z19Var.g0 == null) {
                    z19Var.g0 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, 0, -16777216, Shader.TileMode.CLAMP);
                }
                if (f >= 0.0f) {
                    f10 = 1.0f;
                    matrix.setScale(1.0f, f29);
                    matrix.postTranslate(0.0f, (f28 - (Math.max(-1.0f, ((f * 470.0f) - 38.5f) / Math.min(45.0f, 250.0f / f32)) * f29)) - (f29 / 2.0f));
                } else {
                    f10 = 1.0f;
                    matrix.setScale(1.0f, f29);
                    matrix.postTranslate(0.0f, ((Math.max(-1.0f, (((-f) * 150.0f) - 76.5f) / Math.min(25.0f, 60.0f / Math.max(1.0f, f32 - 1.0f))) * f29) + max5) - (f29 / 2.0f));
                }
                z19Var.g0.setLocalMatrix(matrix);
                Paint paint7 = paint;
                paint7.setShader(z19Var.g0);
                if (paint7.getXfermode() == null) {
                    paint7.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
                }
                canvas = canvas5;
                canvas.drawRect(0.0f, 0.0f, width, f19Var2.getHeight(), paint7);
                f19Var2.invalidate();
            } else {
                canvas = canvas5;
                f10 = 1.0f;
            }
            wy3 wy3Var2 = z19Var.y;
            if (wy3Var2 != null) {
                RectF rectF4 = wy3Var2.G;
                if (wy3Var2.y > 0.003f && !rectF4.isEmpty()) {
                    RectF rectF5 = rectF;
                    rectF5.set(rectF4);
                    fArr[0] = rectF4.height() / 2.0f;
                    fArr[1] = wy3Var2.E;
                    z19Var.y.getLocationOnScreen(iArr6);
                    int[] iArr9 = iArr;
                    f19Var2.getLocationOnScreen(iArr9);
                    if (f19Var2.getScaleX() > 0.01f) {
                        f11 = f19Var2.getScaleX();
                    } else {
                        f11 = f10;
                    }
                    if (f19Var2.getScaleY() > 0.01f) {
                        f12 = f19Var2.getScaleY();
                    } else {
                        f12 = f10;
                    }
                    float f33 = iArr6[0] - iArr9[0];
                    float f34 = iArr6[1] - iArr9[1];
                    rectF5.set((rectF5.left + f33) / f11, (rectF5.top + f34) / f12, (rectF5.right + f33) / f11, (rectF5.bottom + f34) / f12);
                    fArr[0] = fArr[0] / f12;
                    paint6.setAlpha((int) (fArr[1] * 255.0f));
                    float f35 = fArr[0];
                    canvas.drawRoundRect(rectF5, f35, f35, paint6);
                }
            }
        }
    }

    public final Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
