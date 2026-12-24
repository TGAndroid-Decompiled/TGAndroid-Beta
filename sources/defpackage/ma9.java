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
public final class ma9 implements Consumer {
    public final sa9 a;
    public final z99 b;
    public final da9 c;

    public ma9(sa9 sa9Var, z99 z99Var, da9 da9Var) {
        this.a = sa9Var;
        this.b = z99Var;
        this.c = da9Var;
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
        z99 z99Var;
        float max2;
        Canvas canvas3 = (Canvas) obj;
        sa9 sa9Var = this.a;
        float[] fArr = sa9Var.T;
        int[] iArr5 = sa9Var.V;
        int[] iArr6 = sa9Var.U;
        RectF rectF2 = sa9Var.S;
        RectF rectF3 = sa9Var.i0;
        Paint paint3 = sa9Var.P;
        Paint paint4 = sa9Var.K;
        int[] iArr7 = sa9Var.N;
        Paint paint5 = sa9Var.h0;
        int[] iArr8 = sa9Var.M;
        Paint paint6 = sa9Var.R;
        Matrix matrix = sa9Var.Q;
        z99 z99Var2 = this.b;
        if (z99Var2.isVerticalScrollBarEnabled()) {
            z99Var2.setVerticalScrollBarEnabled(false);
        }
        if (!sa9Var.f0) {
            iArr = iArr5;
            qa9 qa9Var = sa9Var.h;
            if (qa9Var != null) {
                sa9Var.f0 = true;
                sa9.a0(qa9Var);
            }
        } else {
            iArr = iArr5;
        }
        if (sa9Var.h != null && !Float.isNaN(sa9Var.L)) {
            hb9 hb9Var = sa9Var.d;
            if (hb9Var != null) {
                if (hb9Var.h1 < 0.5f) {
                    f = (-Utilities.l(((float) (AnimationUtils.currentAnimationTimeMillis() - hb9Var.e6)) / 150.0f)) - 1.0E-4f;
                } else if (!hb9Var.f6) {
                    f = 0.0f;
                } else {
                    f = Utilities.l(((float) (AnimationUtils.currentAnimationTimeMillis() - hb9Var.d6)) / 470.0f);
                }
            } else {
                f = 1.0f;
            }
            hb9 hb9Var2 = sa9Var.d;
            if (hb9Var2 != null && hb9Var2.h1 > 0.5f) {
                z = true;
            } else {
                z = false;
            }
            if (hb9Var2 != null) {
                f2 = Utilities.l(hb9Var2.g1);
            } else {
                f2 = 1.0f;
            }
            float f16 = 1.0f - f2;
            boolean z3 = z;
            float i = xr1.i(f16, f16, f16, 1.0f);
            if (z3) {
                f3 = sa9Var.d.V0();
            } else {
                f3 = -1.0f;
            }
            int i2 = (f3 > 0.0f ? 1 : (f3 == 0.0f ? 0 : -1));
            if (i2 >= 0) {
                float f17 = 1.0f - f3;
                max = ((1.0f - ((f17 * f17) * f17)) * 0.25f) + 0.75f;
                f4 = f3;
            } else if (f2 >= 0.999f) {
                f4 = f3;
                max = 1.0f;
            } else {
                f4 = f3;
                max = Math.max(z99Var2.getScaleX(), (0.25f * i) + 0.75f);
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
            if (i2 >= 0 && f4 < f5) {
                f7 = f5;
                sa9Var.d.invalidate();
            } else {
                f7 = f5;
            }
            if (max < f7) {
                z99Var2.postInvalidateOnAnimation();
            }
            if (z99Var2.getScaleX() != max) {
                View view = z99Var2;
                float f18 = 0.0f;
                while (true) {
                    paint = paint5;
                    if (view == null || view == sa9Var.h || !(view.getParent() instanceof View)) {
                        break;
                    }
                    f18 += view.getTop();
                    view = (View) view.getParent();
                    paint5 = paint;
                }
                if (Float.isNaN(sa9Var.L)) {
                    max2 = z99Var2.getHeight();
                } else {
                    max2 = Math.max(0.0f, Math.min(z99Var2.getHeight(), sa9Var.L - f18));
                }
                z99Var2.setPivotX(z99Var2.getWidth() / 2.0f);
                z99Var2.setPivotY(max2);
                z99Var2.setScaleX(max);
                z99Var2.setScaleY(max);
            } else {
                paint = paint5;
            }
            if (z99Var2.getAlpha() != f6) {
                z99Var2.setAlpha(f6);
            }
            z99Var2.getLocationOnScreen(iArr8);
            sa9Var.h.getLocationOnScreen(iArr7);
            float f19 = iArr8[1] - iArr7[1];
            if (z99Var2.getScaleY() > 0.01f) {
                f8 = z99Var2.getScaleY();
            } else {
                f8 = 1.0f;
            }
            float width = z99Var2.getWidth();
            if (sa9Var.W == null) {
                LinearGradient j0 = sa9.j0(false);
                sa9Var.W = j0;
                paint4.setShader(j0);
                iArr2 = iArr7;
                PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
                paint4.setXfermode(new PorterDuffXfermode(mode));
                LinearGradient j02 = sa9.j0(true);
                sa9Var.O = j02;
                paint3.setShader(j02);
                paint3.setXfermode(new PorterDuffXfermode(mode));
                paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            } else {
                iArr2 = iArr7;
            }
            da9 da9Var = this.c;
            da9Var.getLocationOnScreen(iArr8);
            float f20 = iArr8[1] - iArr2[1];
            float f21 = (f20 - f19) / f8;
            float M = ((bm.M(12.0f) + da9Var.getHeight()) / f8) + f21;
            n14 n14Var = sa9Var.y;
            if (n14Var != null) {
                float height = (f20 + da9Var.getHeight()) - sa9Var.d0;
                paint2 = paint3;
                if (n14Var.L != height) {
                    n14Var.L = height;
                    n14Var.invalidate();
                }
            } else {
                paint2 = paint3;
            }
            da9Var.getLocationOnScreen(sa9Var.j0);
            z99Var2.getLocationOnScreen(sa9Var.k0);
            float scaleX = (iArr3[0] - iArr4[0]) / z99Var2.getScaleX();
            float f22 = f8;
            rectF3.set((sa9Var.b0 / f8) + scaleX, (sa9Var.c0 / f8) + f21, ((da9Var.getWidth() - sa9Var.b0) / f8) + scaleX, ((da9Var.getHeight() - sa9Var.d0) / f22) + f21);
            paint6.setAlpha(255);
            canvas3.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint6);
            matrix.setScale(1.0f, M - f21);
            matrix.postTranslate(0.0f, f21);
            sa9Var.O.setLocalMatrix(matrix);
            Canvas canvas4 = canvas3;
            canvas4.drawRect(0.0f, Math.min(f21, (-f19) / f22), width, M, paint2);
            float M2 = bm.M(10.0f);
            float f23 = ((sa9Var.L - f19) - M2) / f22;
            float f24 = M2 / f22;
            matrix.setScale(1.0f, f24);
            matrix.postTranslate(0.0f, f23);
            sa9Var.W.setLocalMatrix(matrix);
            canvas4.drawRect(0.0f, f23, width, Math.max(f24 + f23, bm.M(200.0f) + z99Var2.getHeight()), paint4);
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
            hb9 hb9Var3 = sa9Var.d;
            float f25 = 90.0f;
            if (hb9Var3 != null) {
                sa9Var.e0 = sa9Var.r - (hb9Var3.H0() - bm.M(8.0f));
                float translationY = da9Var.getTranslationY();
                float f26 = sa9Var.e0;
                if (translationY != f26) {
                    da9Var.setTranslationY(f26);
                    da9Var.invalidate();
                }
                if (f9 < 1.0f) {
                    if (f9 >= 0.0f) {
                        float max3 = Math.max(0.0f, Math.min(1.0f, f9));
                        float f27 = 1.0f - max3;
                        f14 = Math.min(1.0f, max3 / 0.35f);
                        f15 = ((1.0f - ((f27 * f27) * f27)) * 0.15f) + 0.85f;
                    } else {
                        float max4 = Math.max(0.0f, Math.min(1.0f, ((-f9) * 150.0f) / 90.0f));
                        f15 = xr1.i(max4, 0.15f, max4, 1.0f);
                        f14 = 1.0f - max4;
                    }
                } else {
                    f14 = 1.0f;
                    f15 = 1.0f;
                }
                if (da9Var.getScaleX() != f15) {
                    da9Var.setPivotX(da9Var.getWidth() / 2.0f);
                    da9Var.setPivotY(da9Var.getHeight() / 2.0f);
                    da9Var.setScaleX(f15);
                    da9Var.setScaleY(f15);
                    da9Var.invalidate();
                }
                if (da9Var.getAlpha() != f14) {
                    da9Var.setAlpha(f14);
                }
                if ((f15 != 1.0f || f14 != 1.0f) && (z99Var = sa9Var.a0) != null) {
                    z99Var.postInvalidateOnAnimation();
                }
            }
            float max5 = Math.max(0.0f, -f19);
            float f28 = sa9Var.L - f19;
            int i3 = 0;
            float f29 = 0.0f;
            while (true) {
                float f30 = f25;
                if (i3 >= z99Var2.getChildCount()) {
                    break;
                }
                View childAt = z99Var2.getChildAt(i3);
                if (!(childAt instanceof y99)) {
                    canvas2 = canvas4;
                } else {
                    y99 y99Var = (y99) childAt;
                    if (f29 == 0.0f) {
                        f29 = childAt.getHeight();
                    }
                    if (z2 && f29 > 0.0f) {
                        float B = xu2.B(f28, max5, f29, 1.0f);
                        float height2 = (childAt.getHeight() / 2.0f) + childAt.getTop();
                        if (f >= 0.0f) {
                            canvas2 = canvas4;
                            f13 = (hb9.S(Math.max(0.0f, Math.min(1.0f, ((f * 470.0f) - (Math.max(0.0f, ((f28 - height2) / f29) - 0.5f) * Math.min(45.0f, 250.0f / B))) / 220.0f)), 1.2f) * 0.5f) + 0.5f;
                        } else {
                            canvas2 = canvas4;
                            float max6 = Math.max(0.0f, Math.min(1.0f, (((-f) * 150.0f) - (Math.max(0.0f, ((height2 - max5) / f29) - 0.5f) * Math.min(25.0f, 60.0f / Math.max(1.0f, B - 1.0f)))) / f30));
                            f13 = xr1.i(max6, 0.4f, max6, 1.0f);
                        }
                    } else {
                        canvas2 = canvas4;
                        f13 = 1.0f;
                    }
                    if (y99Var.r != f13) {
                        y99Var.r = f13;
                        y99Var.invalidate();
                    }
                }
                i3++;
                f25 = f30;
                canvas4 = canvas2;
            }
            Canvas canvas5 = canvas4;
            if (z2 && f29 > 0.0f) {
                float B2 = xu2.B(f28, max5, f29, 1.0f);
                if (sa9Var.g0 == null) {
                    sa9Var.g0 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, 0, -16777216, Shader.TileMode.CLAMP);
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
                sa9Var.g0.setLocalMatrix(matrix);
                Paint paint7 = paint;
                paint7.setShader(sa9Var.g0);
                if (paint7.getXfermode() == null) {
                    paint7.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
                }
                canvas = canvas5;
                canvas.drawRect(0.0f, 0.0f, width, z99Var2.getHeight(), paint7);
                z99Var2.invalidate();
            } else {
                canvas = canvas5;
                f10 = 1.0f;
            }
            n14 n14Var2 = sa9Var.y;
            if (n14Var2 != null) {
                RectF rectF4 = n14Var2.G;
                if (n14Var2.y > 0.003f && !rectF4.isEmpty()) {
                    RectF rectF5 = rectF;
                    rectF5.set(rectF4);
                    fArr[0] = rectF4.height() / 2.0f;
                    fArr[1] = n14Var2.E;
                    sa9Var.y.getLocationOnScreen(iArr6);
                    int[] iArr9 = iArr;
                    z99Var2.getLocationOnScreen(iArr9);
                    if (z99Var2.getScaleX() > 0.01f) {
                        f11 = z99Var2.getScaleX();
                    } else {
                        f11 = f10;
                    }
                    if (z99Var2.getScaleY() > 0.01f) {
                        f12 = z99Var2.getScaleY();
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
