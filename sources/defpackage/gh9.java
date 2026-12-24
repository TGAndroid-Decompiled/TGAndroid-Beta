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
public final class gh9 implements Consumer {
    public final mh9 a;
    public final sg9 b;
    public final wg9 c;

    public gh9(mh9 mh9Var, sg9 sg9Var, wg9 wg9Var) {
        this.a = mh9Var;
        this.b = sg9Var;
        this.c = wg9Var;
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
        sg9 sg9Var;
        float z3;
        Canvas canvas3 = (Canvas) obj;
        mh9 mh9Var = this.a;
        float[] fArr = mh9Var.W;
        int[] iArr4 = mh9Var.Y;
        int[] iArr5 = mh9Var.X;
        RectF rectF2 = mh9Var.V;
        RectF rectF3 = mh9Var.l0;
        Paint paint2 = mh9Var.S;
        Paint paint3 = mh9Var.N;
        int[] iArr6 = mh9Var.Q;
        Paint paint4 = mh9Var.k0;
        int[] iArr7 = mh9Var.P;
        Paint paint5 = mh9Var.U;
        Matrix matrix2 = mh9Var.T;
        sg9 sg9Var2 = this.b;
        if (sg9Var2.isVerticalScrollBarEnabled()) {
            sg9Var2.setVerticalScrollBarEnabled(false);
        }
        if (!mh9Var.i0) {
            iArr = iArr4;
            kh9 kh9Var = mh9Var.h;
            if (kh9Var != null) {
                mh9Var.i0 = true;
                mh9.h0(kh9Var);
            }
        } else {
            iArr = iArr4;
        }
        if (mh9Var.h != null && !Float.isNaN(mh9Var.O)) {
            bi9 bi9Var = mh9Var.d;
            if (bi9Var != null) {
                if (bi9Var.k1 < 0.5f) {
                    f = (-Utilities.l(((float) (AnimationUtils.currentAnimationTimeMillis() - bi9Var.h6)) / 150.0f)) - 1.0E-4f;
                } else if (!bi9Var.i6) {
                    f = 0.0f;
                } else {
                    f = Utilities.l(((float) (AnimationUtils.currentAnimationTimeMillis() - bi9Var.g6)) / 470.0f);
                }
            } else {
                f = 1.0f;
            }
            bi9 bi9Var2 = mh9Var.d;
            if (bi9Var2 != null && bi9Var2.k1 > 0.5f) {
                z = true;
            } else {
                z = false;
            }
            if (bi9Var2 != null) {
                f2 = Utilities.l(bi9Var2.j1);
            } else {
                f2 = 1.0f;
            }
            float f18 = 1.0f - f2;
            boolean z4 = z;
            float f19 = ds1.f(f18, f18, f18, 1.0f);
            if (z4) {
                f3 = mh9Var.d.V0();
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
                max = Math.max(sg9Var2.getScaleX(), (0.25f * f19) + 0.75f);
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
                mh9Var.d.invalidate();
            } else {
                f7 = f5;
            }
            if (max < f7) {
                sg9Var2.postInvalidateOnAnimation();
            }
            if (sg9Var2.getScaleX() != max) {
                paint = paint4;
                View view = sg9Var2;
                float f21 = 0.0f;
                while (true) {
                    f8 = f;
                    if (view == null || view == mh9Var.h || !(view.getParent() instanceof View)) {
                        break;
                    }
                    f21 += view.getTop();
                    view = (View) view.getParent();
                    f = f8;
                }
                if (Float.isNaN(mh9Var.O)) {
                    z3 = sg9Var2.getHeight();
                    matrix = matrix2;
                } else {
                    matrix = matrix2;
                    z3 = xyb.z(mh9Var.O, f21, sg9Var2.getHeight(), 0.0f);
                }
                sg9Var2.setPivotX(sg9Var2.getWidth() / 2.0f);
                sg9Var2.setPivotY(z3);
                sg9Var2.setScaleX(max);
                sg9Var2.setScaleY(max);
            } else {
                f8 = f;
                paint = paint4;
                matrix = matrix2;
            }
            if (sg9Var2.getAlpha() != f6) {
                sg9Var2.setAlpha(f6);
            }
            sg9Var2.getLocationOnScreen(iArr7);
            mh9Var.h.getLocationOnScreen(iArr6);
            float f22 = iArr7[1] - iArr6[1];
            if (sg9Var2.getScaleY() > 0.01f) {
                f9 = sg9Var2.getScaleY();
            } else {
                f9 = 1.0f;
            }
            float width = sg9Var2.getWidth();
            if (mh9Var.Z == null) {
                LinearGradient q0 = mh9.q0(false);
                mh9Var.Z = q0;
                paint3.setShader(q0);
                PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
                paint3.setXfermode(new PorterDuffXfermode(mode));
                LinearGradient q02 = mh9.q0(true);
                mh9Var.R = q02;
                paint2.setShader(q02);
                paint2.setXfermode(new PorterDuffXfermode(mode));
                paint5.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            }
            wg9 wg9Var = this.c;
            wg9Var.getLocationOnScreen(iArr7);
            float f23 = iArr7[1] - iArr6[1];
            float f24 = (f23 - f22) / f9;
            float M = ((cn.M(12.0f) + wg9Var.getHeight()) / f9) + f24;
            q54 q54Var = mh9Var.y;
            if (q54Var != null) {
                float height = (f23 + wg9Var.getHeight()) - mh9Var.g0;
                if (q54Var.O != height) {
                    q54Var.O = height;
                    q54Var.invalidate();
                }
            }
            wg9Var.getLocationOnScreen(mh9Var.m0);
            sg9Var2.getLocationOnScreen(mh9Var.n0);
            float scaleX = (iArr2[0] - iArr3[0]) / sg9Var2.getScaleX();
            rectF3.set((mh9Var.e0 / f9) + scaleX, (mh9Var.f0 / f9) + f24, ((wg9Var.getWidth() - mh9Var.e0) / f9) + scaleX, ((wg9Var.getHeight() - mh9Var.g0) / f9) + f24);
            paint5.setAlpha(255);
            canvas3.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint5);
            Matrix matrix3 = matrix;
            matrix3.setScale(1.0f, M - f24);
            matrix3.postTranslate(0.0f, f24);
            mh9Var.R.setLocalMatrix(matrix3);
            Canvas canvas4 = canvas3;
            canvas4.drawRect(0.0f, Math.min(f24, (-f22) / f9), width, M, paint2);
            float M2 = cn.M(10.0f);
            float f25 = ((mh9Var.O - f22) - M2) / f9;
            float f26 = M2 / f9;
            matrix3.setScale(1.0f, f26);
            matrix3.postTranslate(0.0f, f25);
            mh9Var.Z.setLocalMatrix(matrix3);
            canvas4.drawRect(0.0f, f25, width, Math.max(f26 + f25, cn.M(200.0f) + sg9Var2.getHeight()), paint3);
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
            bi9 bi9Var3 = mh9Var.d;
            float f27 = 90.0f;
            if (bi9Var3 != null) {
                mh9Var.h0 = mh9Var.r - (bi9Var3.H0() - cn.M(8.0f));
                float translationY = wg9Var.getTranslationY();
                float f28 = mh9Var.h0;
                if (translationY != f28) {
                    wg9Var.setTranslationY(f28);
                    wg9Var.invalidate();
                }
                if (f10 < 1.0f) {
                    if (f10 >= 0.0f) {
                        float max2 = Math.max(0.0f, Math.min(1.0f, f10));
                        float f29 = 1.0f - max2;
                        f16 = Math.min(1.0f, max2 / 0.35f);
                        f17 = ((1.0f - ((f29 * f29) * f29)) * 0.15f) + 0.85f;
                    } else {
                        float max3 = Math.max(0.0f, Math.min(1.0f, ((-f10) * 150.0f) / 90.0f));
                        f17 = ds1.f(max3, 0.15f, max3, 1.0f);
                        f16 = 1.0f - max3;
                    }
                } else {
                    f16 = 1.0f;
                    f17 = 1.0f;
                }
                if (wg9Var.getScaleX() != f17) {
                    wg9Var.setPivotX(wg9Var.getWidth() / 2.0f);
                    wg9Var.setPivotY(wg9Var.getHeight() / 2.0f);
                    wg9Var.setScaleX(f17);
                    wg9Var.setScaleY(f17);
                    wg9Var.invalidate();
                }
                if (wg9Var.getAlpha() != f16) {
                    wg9Var.setAlpha(f16);
                }
                if ((f17 != 1.0f || f16 != 1.0f) && (sg9Var = mh9Var.d0) != null) {
                    sg9Var.postInvalidateOnAnimation();
                }
            }
            float max4 = Math.max(0.0f, -f22);
            float f30 = mh9Var.O - f22;
            int i2 = 0;
            float f31 = 0.0f;
            while (true) {
                float f32 = f27;
                if (i2 >= sg9Var2.getChildCount()) {
                    break;
                }
                View childAt = sg9Var2.getChildAt(i2);
                if (!(childAt instanceof rg9)) {
                    f14 = f8;
                    canvas2 = canvas4;
                } else {
                    rg9 rg9Var = (rg9) childAt;
                    if (f31 == 0.0f) {
                        f31 = childAt.getHeight();
                    }
                    if (z2 && f31 > 0.0f) {
                        float C = ax2.C(f30, max4, f31, 1.0f);
                        float height2 = (childAt.getHeight() / 2.0f) + childAt.getTop();
                        if (f8 >= 0.0f) {
                            f14 = f8;
                            canvas2 = canvas4;
                            f15 = (bi9.S(Math.max(0.0f, Math.min(1.0f, ((f8 * 470.0f) - (Math.max(0.0f, ((f30 - height2) / f31) - 0.5f) * Math.min(45.0f, 250.0f / C))) / 220.0f)), 1.2f) * 0.5f) + 0.5f;
                        } else {
                            f14 = f8;
                            canvas2 = canvas4;
                            float max5 = Math.max(0.0f, Math.min(1.0f, (((-f14) * 150.0f) - (Math.max(0.0f, ((height2 - max4) / f31) - 0.5f) * Math.min(25.0f, 60.0f / Math.max(1.0f, C - 1.0f)))) / f32));
                            f15 = ds1.f(max5, 0.4f, max5, 1.0f);
                        }
                    } else {
                        f14 = f8;
                        canvas2 = canvas4;
                        f15 = 1.0f;
                    }
                    if (rg9Var.r != f15) {
                        rg9Var.r = f15;
                        rg9Var.invalidate();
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
                float C2 = ax2.C(f30, max4, f31, 1.0f);
                if (mh9Var.j0 == null) {
                    mh9Var.j0 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, 0, -16777216, Shader.TileMode.CLAMP);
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
                mh9Var.j0.setLocalMatrix(matrix3);
                Paint paint6 = paint;
                paint6.setShader(mh9Var.j0);
                if (paint6.getXfermode() == null) {
                    paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
                }
                canvas = canvas5;
                canvas.drawRect(0.0f, 0.0f, width, sg9Var2.getHeight(), paint6);
                sg9Var2.invalidate();
            } else {
                canvas = canvas5;
                f11 = 1.0f;
            }
            q54 q54Var2 = mh9Var.y;
            if (q54Var2 != null) {
                RectF rectF4 = q54Var2.J;
                if (q54Var2.y > 0.003f && !rectF4.isEmpty()) {
                    RectF rectF5 = rectF;
                    rectF5.set(rectF4);
                    fArr[0] = rectF4.height() / 2.0f;
                    fArr[1] = q54Var2.H;
                    mh9Var.y.getLocationOnScreen(iArr5);
                    int[] iArr8 = iArr;
                    sg9Var2.getLocationOnScreen(iArr8);
                    if (sg9Var2.getScaleX() > 0.01f) {
                        f12 = sg9Var2.getScaleX();
                    } else {
                        f12 = f11;
                    }
                    if (sg9Var2.getScaleY() > 0.01f) {
                        f13 = sg9Var2.getScaleY();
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
