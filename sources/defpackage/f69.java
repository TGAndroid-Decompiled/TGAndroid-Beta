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
public final class f69 implements Consumer {
    public final l69 a;
    public final r59 b;
    public final v59 c;

    public f69(l69 l69Var, r59 r59Var, v59 v59Var) {
        this.a = l69Var;
        this.b = r59Var;
        this.c = v59Var;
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
        r59 r59Var;
        float max2;
        Canvas canvas3 = (Canvas) obj;
        l69 l69Var = this.a;
        float[] fArr = l69Var.T;
        int[] iArr5 = l69Var.V;
        int[] iArr6 = l69Var.U;
        RectF rectF2 = l69Var.S;
        RectF rectF3 = l69Var.i0;
        Paint paint3 = l69Var.P;
        Paint paint4 = l69Var.K;
        int[] iArr7 = l69Var.N;
        Paint paint5 = l69Var.h0;
        int[] iArr8 = l69Var.M;
        Paint paint6 = l69Var.R;
        Matrix matrix = l69Var.Q;
        r59 r59Var2 = this.b;
        if (r59Var2.isVerticalScrollBarEnabled()) {
            r59Var2.setVerticalScrollBarEnabled(false);
        }
        if (!l69Var.f0) {
            iArr = iArr5;
            j69 j69Var = l69Var.h;
            if (j69Var != null) {
                l69Var.f0 = true;
                l69.a0(j69Var);
            }
        } else {
            iArr = iArr5;
        }
        if (l69Var.h != null && !Float.isNaN(l69Var.L)) {
            z69 z69Var = l69Var.d;
            if (z69Var != null) {
                if (z69Var.h1 < 0.5f) {
                    f = (-Utilities.l(((float) (AnimationUtils.currentAnimationTimeMillis() - z69Var.e6)) / 150.0f)) - 1.0E-4f;
                } else if (!z69Var.f6) {
                    f = 0.0f;
                } else {
                    f = Utilities.l(((float) (AnimationUtils.currentAnimationTimeMillis() - z69Var.d6)) / 470.0f);
                }
            } else {
                f = 1.0f;
            }
            z69 z69Var2 = l69Var.d;
            if (z69Var2 != null && z69Var2.h1 > 0.5f) {
                z = true;
            } else {
                z = false;
            }
            if (z69Var2 != null) {
                f2 = Utilities.l(z69Var2.g1);
            } else {
                f2 = 1.0f;
            }
            float f16 = 1.0f - f2;
            boolean z3 = z;
            float g = cq1.g(f16, f16, f16, 1.0f);
            if (z3) {
                f3 = l69Var.d.V0();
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
                max = Math.max(r59Var2.getScaleX(), (0.25f * g) + 0.75f);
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
                l69Var.d.invalidate();
            } else {
                f7 = f5;
            }
            if (max < f7) {
                r59Var2.postInvalidateOnAnimation();
            }
            if (r59Var2.getScaleX() != max) {
                View view = r59Var2;
                float f18 = 0.0f;
                while (true) {
                    paint = paint5;
                    if (view == null || view == l69Var.h || !(view.getParent() instanceof View)) {
                        break;
                    }
                    f18 += view.getTop();
                    view = (View) view.getParent();
                    paint5 = paint;
                }
                if (Float.isNaN(l69Var.L)) {
                    max2 = r59Var2.getHeight();
                } else {
                    max2 = Math.max(0.0f, Math.min(r59Var2.getHeight(), l69Var.L - f18));
                }
                r59Var2.setPivotX(r59Var2.getWidth() / 2.0f);
                r59Var2.setPivotY(max2);
                r59Var2.setScaleX(max);
                r59Var2.setScaleY(max);
            } else {
                paint = paint5;
            }
            if (r59Var2.getAlpha() != f6) {
                r59Var2.setAlpha(f6);
            }
            r59Var2.getLocationOnScreen(iArr8);
            l69Var.h.getLocationOnScreen(iArr7);
            float f19 = iArr8[1] - iArr7[1];
            if (r59Var2.getScaleY() > 0.01f) {
                f8 = r59Var2.getScaleY();
            } else {
                f8 = 1.0f;
            }
            float width = r59Var2.getWidth();
            if (l69Var.W == null) {
                LinearGradient j0 = l69.j0(false);
                l69Var.W = j0;
                paint4.setShader(j0);
                iArr2 = iArr7;
                PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
                paint4.setXfermode(new PorterDuffXfermode(mode));
                LinearGradient j02 = l69.j0(true);
                l69Var.O = j02;
                paint3.setShader(j02);
                paint3.setXfermode(new PorterDuffXfermode(mode));
                paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            } else {
                iArr2 = iArr7;
            }
            v59 v59Var = this.c;
            v59Var.getLocationOnScreen(iArr8);
            float f20 = iArr8[1] - iArr2[1];
            float f21 = (f20 - f19) / f8;
            float M = ((pl.M(12.0f) + v59Var.getHeight()) / f8) + f21;
            r04 r04Var = l69Var.y;
            if (r04Var != null) {
                float height = (f20 + v59Var.getHeight()) - l69Var.d0;
                paint2 = paint3;
                if (r04Var.L != height) {
                    r04Var.L = height;
                    r04Var.invalidate();
                }
            } else {
                paint2 = paint3;
            }
            v59Var.getLocationOnScreen(l69Var.j0);
            r59Var2.getLocationOnScreen(l69Var.k0);
            float scaleX = (iArr3[0] - iArr4[0]) / r59Var2.getScaleX();
            float f22 = f8;
            rectF3.set((l69Var.b0 / f8) + scaleX, (l69Var.c0 / f8) + f21, ((v59Var.getWidth() - l69Var.b0) / f8) + scaleX, ((v59Var.getHeight() - l69Var.d0) / f22) + f21);
            paint6.setAlpha(255);
            canvas3.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint6);
            matrix.setScale(1.0f, M - f21);
            matrix.postTranslate(0.0f, f21);
            l69Var.O.setLocalMatrix(matrix);
            Canvas canvas4 = canvas3;
            canvas4.drawRect(0.0f, Math.min(f21, (-f19) / f22), width, M, paint2);
            float M2 = pl.M(10.0f);
            float f23 = ((l69Var.L - f19) - M2) / f22;
            float f24 = M2 / f22;
            matrix.setScale(1.0f, f24);
            matrix.postTranslate(0.0f, f23);
            l69Var.W.setLocalMatrix(matrix);
            canvas4.drawRect(0.0f, f23, width, Math.max(f24 + f23, pl.M(200.0f) + r59Var2.getHeight()), paint4);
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
            z69 z69Var3 = l69Var.d;
            float f25 = 90.0f;
            if (z69Var3 != null) {
                l69Var.e0 = l69Var.r - (z69Var3.H0() - pl.M(8.0f));
                float translationY = v59Var.getTranslationY();
                float f26 = l69Var.e0;
                if (translationY != f26) {
                    v59Var.setTranslationY(f26);
                    v59Var.invalidate();
                }
                if (f9 < 1.0f) {
                    if (f9 >= 0.0f) {
                        float max3 = Math.max(0.0f, Math.min(1.0f, f9));
                        float f27 = 1.0f - max3;
                        f14 = Math.min(1.0f, max3 / 0.35f);
                        f15 = ((1.0f - ((f27 * f27) * f27)) * 0.15f) + 0.85f;
                    } else {
                        float max4 = Math.max(0.0f, Math.min(1.0f, ((-f9) * 150.0f) / 90.0f));
                        f15 = cq1.g(max4, 0.15f, max4, 1.0f);
                        f14 = 1.0f - max4;
                    }
                } else {
                    f14 = 1.0f;
                    f15 = 1.0f;
                }
                if (v59Var.getScaleX() != f15) {
                    v59Var.setPivotX(v59Var.getWidth() / 2.0f);
                    v59Var.setPivotY(v59Var.getHeight() / 2.0f);
                    v59Var.setScaleX(f15);
                    v59Var.setScaleY(f15);
                    v59Var.invalidate();
                }
                if (v59Var.getAlpha() != f14) {
                    v59Var.setAlpha(f14);
                }
                if ((f15 != 1.0f || f14 != 1.0f) && (r59Var = l69Var.a0) != null) {
                    r59Var.postInvalidateOnAnimation();
                }
            }
            float max5 = Math.max(0.0f, -f19);
            float f28 = l69Var.L - f19;
            int i2 = 0;
            float f29 = 0.0f;
            while (true) {
                float f30 = f25;
                if (i2 >= r59Var2.getChildCount()) {
                    break;
                }
                View childAt = r59Var2.getChildAt(i2);
                if (!(childAt instanceof q59)) {
                    canvas2 = canvas4;
                } else {
                    q59 q59Var = (q59) childAt;
                    if (f29 == 0.0f) {
                        f29 = childAt.getHeight();
                    }
                    if (z2 && f29 > 0.0f) {
                        float B = zt2.B(f28, max5, f29, 1.0f);
                        float height2 = (childAt.getHeight() / 2.0f) + childAt.getTop();
                        if (f >= 0.0f) {
                            canvas2 = canvas4;
                            f13 = (z69.S(Math.max(0.0f, Math.min(1.0f, ((f * 470.0f) - (Math.max(0.0f, ((f28 - height2) / f29) - 0.5f) * Math.min(45.0f, 250.0f / B))) / 220.0f)), 1.2f) * 0.5f) + 0.5f;
                        } else {
                            canvas2 = canvas4;
                            float max6 = Math.max(0.0f, Math.min(1.0f, (((-f) * 150.0f) - (Math.max(0.0f, ((height2 - max5) / f29) - 0.5f) * Math.min(25.0f, 60.0f / Math.max(1.0f, B - 1.0f)))) / f30));
                            f13 = cq1.g(max6, 0.4f, max6, 1.0f);
                        }
                    } else {
                        canvas2 = canvas4;
                        f13 = 1.0f;
                    }
                    if (q59Var.r != f13) {
                        q59Var.r = f13;
                        q59Var.invalidate();
                    }
                }
                i2++;
                f25 = f30;
                canvas4 = canvas2;
            }
            Canvas canvas5 = canvas4;
            if (z2 && f29 > 0.0f) {
                float B2 = zt2.B(f28, max5, f29, 1.0f);
                if (l69Var.g0 == null) {
                    l69Var.g0 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, 0, -16777216, Shader.TileMode.CLAMP);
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
                l69Var.g0.setLocalMatrix(matrix);
                Paint paint7 = paint;
                paint7.setShader(l69Var.g0);
                if (paint7.getXfermode() == null) {
                    paint7.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
                }
                canvas = canvas5;
                canvas.drawRect(0.0f, 0.0f, width, r59Var2.getHeight(), paint7);
                r59Var2.invalidate();
            } else {
                canvas = canvas5;
                f10 = 1.0f;
            }
            r04 r04Var2 = l69Var.y;
            if (r04Var2 != null) {
                RectF rectF4 = r04Var2.G;
                if (r04Var2.y > 0.003f && !rectF4.isEmpty()) {
                    RectF rectF5 = rectF;
                    rectF5.set(rectF4);
                    fArr[0] = rectF4.height() / 2.0f;
                    fArr[1] = r04Var2.E;
                    l69Var.y.getLocationOnScreen(iArr6);
                    int[] iArr9 = iArr;
                    r59Var2.getLocationOnScreen(iArr9);
                    if (r59Var2.getScaleX() > 0.01f) {
                        f11 = r59Var2.getScaleX();
                    } else {
                        f11 = f10;
                    }
                    if (r59Var2.getScaleY() > 0.01f) {
                        f12 = r59Var2.getScaleY();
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
