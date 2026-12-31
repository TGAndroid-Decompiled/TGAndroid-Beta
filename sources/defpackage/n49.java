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
public final class n49 implements Consumer {
    public final t49 a;
    public final y39 b;
    public final c49 c;

    public n49(t49 t49Var, y39 y39Var, c49 c49Var) {
        this.a = t49Var;
        this.b = y39Var;
        this.c = c49Var;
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
        float f8;
        Paint paint;
        Matrix matrix;
        float f9;
        int[] iArr2;
        int[] iArr3;
        boolean z2;
        float f10;
        Canvas canvas;
        float f11;
        float f12;
        float f13;
        float f14;
        Canvas canvas2;
        float f15;
        float f16;
        float f17;
        y39 y39Var;
        float z3;
        Canvas canvas3 = (Canvas) obj;
        t49 t49Var = this.a;
        float[] fArr = t49Var.W;
        int[] iArr4 = t49Var.Y;
        int[] iArr5 = t49Var.X;
        RectF rectF2 = t49Var.V;
        RectF rectF3 = t49Var.l0;
        Paint paint2 = t49Var.S;
        Paint paint3 = t49Var.N;
        int[] iArr6 = t49Var.Q;
        Paint paint4 = t49Var.k0;
        int[] iArr7 = t49Var.P;
        Paint paint5 = t49Var.U;
        Matrix matrix2 = t49Var.T;
        y39 y39Var2 = this.b;
        if (y39Var2.isVerticalScrollBarEnabled()) {
            y39Var2.setVerticalScrollBarEnabled(false);
        }
        if (!t49Var.i0) {
            iArr = iArr4;
            r49 r49Var = t49Var.h;
            if (r49Var != null) {
                t49Var.i0 = true;
                t49.f0(r49Var);
            }
        } else {
            iArr = iArr4;
        }
        if (t49Var.h != null && !Float.isNaN(t49Var.O)) {
            h59 h59Var = t49Var.d;
            if (h59Var != null) {
                if (h59Var.k1 < 0.5f) {
                    f = (-Utilities.l(((float) (AnimationUtils.currentAnimationTimeMillis() - h59Var.m6)) / 150.0f)) - 1.0E-4f;
                } else if (!h59Var.n6) {
                    f = 0.0f;
                } else {
                    f = Utilities.l(((float) (AnimationUtils.currentAnimationTimeMillis() - h59Var.l6)) / 470.0f);
                }
            } else {
                f = 1.0f;
            }
            h59 h59Var2 = t49Var.d;
            if (h59Var2 != null && h59Var2.k1 > 0.5f) {
                z = true;
            } else {
                z = false;
            }
            if (h59Var2 != null) {
                f2 = Utilities.l(h59Var2.j1);
            } else {
                f2 = 1.0f;
            }
            float f18 = 1.0f - f2;
            boolean z4 = z;
            float f19 = vp1.f(f18, f18, f18, 1.0f);
            if (z4) {
                f3 = t49Var.d.V0();
            } else {
                f3 = -1.0f;
            }
            int i = (f3 > 0.0f ? 1 : (f3 == 0.0f ? 0 : -1));
            if (i >= 0) {
                float f20 = 1.0f - f3;
                max = ((1.0f - ((f20 * f20) * f20)) * 0.25f) + 0.75f;
                f4 = f3;
            } else if (f2 >= 0.999f) {
                f4 = f3;
                max = 1.0f;
            } else {
                f4 = f3;
                max = Math.max(y39Var2.getScaleX(), (0.25f * f19) + 0.75f);
            }
            if (z4) {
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
                t49Var.d.invalidate();
            } else {
                f7 = f5;
            }
            if (max < f7) {
                y39Var2.postInvalidateOnAnimation();
            }
            if (y39Var2.getScaleX() != max) {
                paint = paint4;
                View view = y39Var2;
                float f21 = 0.0f;
                while (true) {
                    f8 = f;
                    if (view == null || view == t49Var.h || !(view.getParent() instanceof View)) {
                        break;
                    }
                    f21 += view.getTop();
                    view = (View) view.getParent();
                    f = f8;
                }
                if (Float.isNaN(t49Var.O)) {
                    z3 = y39Var2.getHeight();
                    matrix = matrix2;
                } else {
                    matrix = matrix2;
                    z3 = loa.z(t49Var.O, f21, y39Var2.getHeight(), 0.0f);
                }
                y39Var2.setPivotX(y39Var2.getWidth() / 2.0f);
                y39Var2.setPivotY(z3);
                y39Var2.setScaleX(max);
                y39Var2.setScaleY(max);
            } else {
                f8 = f;
                paint = paint4;
                matrix = matrix2;
            }
            if (y39Var2.getAlpha() != f6) {
                y39Var2.setAlpha(f6);
            }
            y39Var2.getLocationOnScreen(iArr7);
            t49Var.h.getLocationOnScreen(iArr6);
            float f22 = iArr7[1] - iArr6[1];
            if (y39Var2.getScaleY() > 0.01f) {
                f9 = y39Var2.getScaleY();
            } else {
                f9 = 1.0f;
            }
            float width = y39Var2.getWidth();
            if (t49Var.Z == null) {
                LinearGradient q0 = t49.q0(false);
                t49Var.Z = q0;
                paint3.setShader(q0);
                PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
                paint3.setXfermode(new PorterDuffXfermode(mode));
                LinearGradient q02 = t49.q0(true);
                t49Var.R = q02;
                paint2.setShader(q02);
                paint2.setXfermode(new PorterDuffXfermode(mode));
                paint5.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            }
            c49 c49Var = this.c;
            c49Var.getLocationOnScreen(iArr7);
            float f23 = iArr7[1] - iArr6[1];
            float f24 = (f23 - f22) / f9;
            float M = ((pm.M(12.0f) + c49Var.getHeight()) / f9) + f24;
            n04 n04Var = t49Var.y;
            if (n04Var != null) {
                float height = (f23 + c49Var.getHeight()) - t49Var.g0;
                if (n04Var.O != height) {
                    n04Var.O = height;
                    n04Var.invalidate();
                }
            }
            c49Var.getLocationOnScreen(t49Var.m0);
            y39Var2.getLocationOnScreen(t49Var.n0);
            float scaleX = (iArr2[0] - iArr3[0]) / y39Var2.getScaleX();
            rectF3.set((t49Var.e0 / f9) + scaleX, (t49Var.f0 / f9) + f24, ((c49Var.getWidth() - t49Var.e0) / f9) + scaleX, ((c49Var.getHeight() - t49Var.g0) / f9) + f24);
            paint5.setAlpha(255);
            canvas3.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint5);
            Matrix matrix3 = matrix;
            matrix3.setScale(1.0f, M - f24);
            matrix3.postTranslate(0.0f, f24);
            t49Var.R.setLocalMatrix(matrix3);
            Canvas canvas4 = canvas3;
            canvas4.drawRect(0.0f, Math.min(f24, (-f22) / f9), width, M, paint2);
            float M2 = pm.M(10.0f);
            float f25 = ((t49Var.O - f22) - M2) / f9;
            float f26 = M2 / f9;
            matrix3.setScale(1.0f, f26);
            matrix3.postTranslate(0.0f, f25);
            t49Var.Z.setLocalMatrix(matrix3);
            canvas4.drawRect(0.0f, f25, width, Math.max(f26 + f25, pm.M(200.0f) + y39Var2.getHeight()), paint3);
            if (f8 < 1.0f && !z4) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z4) {
                f10 = f2;
            } else {
                f10 = f8;
            }
            h59 h59Var3 = t49Var.d;
            float f27 = 90.0f;
            if (h59Var3 != null) {
                t49Var.h0 = t49Var.r - (h59Var3.H0() - pm.M(8.0f));
                float translationY = c49Var.getTranslationY();
                float f28 = t49Var.h0;
                if (translationY != f28) {
                    c49Var.setTranslationY(f28);
                    c49Var.invalidate();
                }
                if (f10 < 1.0f) {
                    if (f10 >= 0.0f) {
                        float max2 = Math.max(0.0f, Math.min(1.0f, f10));
                        float f29 = 1.0f - max2;
                        f16 = Math.min(1.0f, max2 / 0.35f);
                        f17 = ((1.0f - ((f29 * f29) * f29)) * 0.15f) + 0.85f;
                    } else {
                        float max3 = Math.max(0.0f, Math.min(1.0f, ((-f10) * 150.0f) / 90.0f));
                        f17 = vp1.f(max3, 0.15f, max3, 1.0f);
                        f16 = 1.0f - max3;
                    }
                } else {
                    f16 = 1.0f;
                    f17 = 1.0f;
                }
                if (c49Var.getScaleX() != f17) {
                    c49Var.setPivotX(c49Var.getWidth() / 2.0f);
                    c49Var.setPivotY(c49Var.getHeight() / 2.0f);
                    c49Var.setScaleX(f17);
                    c49Var.setScaleY(f17);
                    c49Var.invalidate();
                }
                if (c49Var.getAlpha() != f16) {
                    c49Var.setAlpha(f16);
                }
                if ((f17 != 1.0f || f16 != 1.0f) && (y39Var = t49Var.d0) != null) {
                    y39Var.postInvalidateOnAnimation();
                }
            }
            float max4 = Math.max(0.0f, -f22);
            float f30 = t49Var.O - f22;
            int i2 = 0;
            float f31 = 0.0f;
            while (true) {
                float f32 = f27;
                if (i2 >= y39Var2.getChildCount()) {
                    break;
                }
                View childAt = y39Var2.getChildAt(i2);
                if (!(childAt instanceof x39)) {
                    f14 = f8;
                    canvas2 = canvas4;
                } else {
                    x39 x39Var = (x39) childAt;
                    if (f31 == 0.0f) {
                        f31 = childAt.getHeight();
                    }
                    if (z2 && f31 > 0.0f) {
                        float C = os2.C(f30, max4, f31, 1.0f);
                        float height2 = (childAt.getHeight() / 2.0f) + childAt.getTop();
                        if (f8 >= 0.0f) {
                            f14 = f8;
                            canvas2 = canvas4;
                            f15 = (h59.S(Math.max(0.0f, Math.min(1.0f, ((f8 * 470.0f) - (Math.max(0.0f, ((f30 - height2) / f31) - 0.5f) * Math.min(45.0f, 250.0f / C))) / 220.0f)), 1.2f) * 0.5f) + 0.5f;
                        } else {
                            f14 = f8;
                            canvas2 = canvas4;
                            float max5 = Math.max(0.0f, Math.min(1.0f, (((-f14) * 150.0f) - (Math.max(0.0f, ((height2 - max4) / f31) - 0.5f) * Math.min(25.0f, 60.0f / Math.max(1.0f, C - 1.0f)))) / f32));
                            f15 = vp1.f(max5, 0.4f, max5, 1.0f);
                        }
                    } else {
                        f14 = f8;
                        canvas2 = canvas4;
                        f15 = 1.0f;
                    }
                    if (x39Var.r != f15) {
                        x39Var.r = f15;
                        x39Var.invalidate();
                    }
                }
                i2++;
                f27 = f32;
                canvas4 = canvas2;
                f8 = f14;
            }
            float f33 = f8;
            Canvas canvas5 = canvas4;
            if (z2 && f31 > 0.0f) {
                float C2 = os2.C(f30, max4, f31, 1.0f);
                if (t49Var.j0 == null) {
                    t49Var.j0 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, 0, -16777216, Shader.TileMode.CLAMP);
                }
                if (f33 >= 0.0f) {
                    f11 = 1.0f;
                    matrix3.setScale(1.0f, f31);
                    matrix3.postTranslate(0.0f, (f30 - (Math.max(-1.0f, ((f33 * 470.0f) - 38.5f) / Math.min(45.0f, 250.0f / C2)) * f31)) - (f31 / 2.0f));
                } else {
                    f11 = 1.0f;
                    matrix3.setScale(1.0f, f31);
                    matrix3.postTranslate(0.0f, ((Math.max(-1.0f, (((-f33) * 150.0f) - 76.5f) / Math.min(25.0f, 60.0f / Math.max(1.0f, C2 - 1.0f))) * f31) + max4) - (f31 / 2.0f));
                }
                t49Var.j0.setLocalMatrix(matrix3);
                Paint paint6 = paint;
                paint6.setShader(t49Var.j0);
                if (paint6.getXfermode() == null) {
                    paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
                }
                canvas = canvas5;
                canvas.drawRect(0.0f, 0.0f, width, y39Var2.getHeight(), paint6);
                y39Var2.invalidate();
            } else {
                canvas = canvas5;
                f11 = 1.0f;
            }
            n04 n04Var2 = t49Var.y;
            if (n04Var2 != null) {
                RectF rectF4 = n04Var2.J;
                if (n04Var2.y > 0.003f && !rectF4.isEmpty()) {
                    RectF rectF5 = rectF;
                    rectF5.set(rectF4);
                    fArr[0] = rectF4.height() / 2.0f;
                    fArr[1] = n04Var2.H;
                    t49Var.y.getLocationOnScreen(iArr5);
                    int[] iArr8 = iArr;
                    y39Var2.getLocationOnScreen(iArr8);
                    if (y39Var2.getScaleX() > 0.01f) {
                        f12 = y39Var2.getScaleX();
                    } else {
                        f12 = f11;
                    }
                    if (y39Var2.getScaleY() > 0.01f) {
                        f13 = y39Var2.getScaleY();
                    } else {
                        f13 = f11;
                    }
                    float f34 = iArr5[0] - iArr8[0];
                    float f35 = iArr5[1] - iArr8[1];
                    rectF5.set((rectF5.left + f34) / f12, (rectF5.top + f35) / f13, (rectF5.right + f34) / f12, (rectF5.bottom + f35) / f13);
                    fArr[0] = fArr[0] / f13;
                    paint5.setAlpha((int) (fArr[1] * 255.0f));
                    float f36 = fArr[0];
                    canvas.drawRoundRect(rectF5, f36, f36, paint5);
                }
            }
        }
    }

    public final Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
