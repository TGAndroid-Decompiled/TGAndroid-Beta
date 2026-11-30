package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.a;
public final class f12 extends rqa {
    public int m0;
    public final RectF n0;
    public boolean o0;
    public float p0;
    public final e12 q0;
    public final s12 r0;

    public f12(s12 s12Var, Context context) {
        super(context, null);
        this.r0 = s12Var;
        this.n0 = new RectF();
        this.q0 = new e12(this, this);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        int M;
        int M2;
        float f4;
        float f5;
        int Z0;
        float f6;
        int v0;
        float alpha;
        float f7;
        int i;
        k12 k12Var;
        canvas.save();
        s12 s12Var = this.r0;
        k12 k12Var2 = s12Var.v2;
        j62 j62Var = s12Var.k2;
        if ((k12Var2 == j62Var || (k12Var = s12Var.w2) == j62Var || (k12Var2 == s12Var.d2 && k12Var == null)) && k12Var2 != null) {
            canvas.save();
            float f8 = s12Var.i4;
            boolean z = s12Var.a2;
            q02 q02Var = s12Var.L2;
            p02 p02Var = s12Var.f3;
            canvas.translate(0.0f, f8);
            int alpha2 = (int) (k12Var2.getAlpha() * 255.0f);
            int j = k12Var2.j();
            int M3 = hl.M(13.0f);
            if (p02Var != null) {
                f = p02Var.getAlpha();
            } else {
                f = 0.0f;
            }
            int M4 = M3 + ((int) (f * hl.M(26.0f)));
            if (q02Var != null) {
                f2 = q02Var.getAlpha() * q02Var.getMeasuredHeight();
            } else {
                f2 = 0.0f;
            }
            int i2 = M4 + ((int) f2);
            int Y0 = (s12Var.Y0(0) - s12Var.t0) - i2;
            if (s12Var.B0 == 1 || s12Var.q3 != null) {
                Y0 = (int) (k12Var2.getTranslationY() + Y0);
            }
            int M5 = hl.M(20.0f) + Y0;
            getMeasuredHeight();
            int i3 = s12Var.t0;
            if (j != 0) {
                i3 = a.getCurrentActionBarHeight();
            }
            if (j == 2) {
                if (Y0 < i3) {
                    f5 = dp1.x(i3 - Y0, s12Var.t0, 1.0f, 0.0f);
                    f3 = 1.0f;
                } else {
                    f5 = 1.0f;
                    f3 = 1.0f;
                }
            } else {
                float f9 = i2;
                f3 = 1.0f;
                if (k12Var2 == s12Var.i2) {
                    M = hl.M(11.0f);
                } else {
                    if (k12Var2 == s12Var.g2) {
                        M2 = hl.M(3.0f);
                    } else if (k12Var2 == s12Var.h2) {
                        M2 = hl.M(3.0f);
                    } else {
                        M = hl.M(4.0f);
                    }
                    f4 = f9 - M2;
                    float alpha3 = s12Var.U2.getAlpha();
                    int i4 = (int) (((i3 - f4) + hl.m) * alpha3);
                    Y0 -= i4;
                    M5 -= i4;
                    f5 = 1.0f - alpha3;
                }
                f4 = f9 + M;
                float alpha32 = s12Var.U2.getAlpha();
                int i42 = (int) (((i3 - f4) + hl.m) * alpha32);
                Y0 -= i42;
                M5 -= i42;
                f5 = 1.0f - alpha32;
            }
            if (!z) {
                int i5 = hl.m;
                Y0 += i5;
                M5 += i5;
            }
            if (s12Var.v2.h()) {
                Z0 = s12Var.v2.getCustomBackground();
            } else {
                Z0 = s12Var.Z0(true);
            }
            s12Var.s0.setAlpha(alpha2);
            s12Var.s0.setBounds(0, Y0, getMeasuredWidth(), hl.M(45.0f) + getMeasuredHeight() + s12Var.t0);
            s12Var.s0.draw(canvas);
            RectF rectF = this.n0;
            if (j == 2) {
                xrb.s0.setColor(Z0);
                xrb.s0.setAlpha(alpha2);
                f6 = 24.0f;
                rectF.set(s12Var.u0, s12Var.t0 + Y0, getMeasuredWidth() - s12Var.u0, hl.M(24.0f) + s12Var.t0 + Y0);
            } else {
                f6 = 24.0f;
            }
            if ((f5 != f3 && j != 2) || s12Var.v2.g()) {
                Paint paint = xrb.s0;
                if (s12Var.v2.g()) {
                    Z0 = s12Var.v2.getCustomActionBarBackground();
                }
                paint.setColor(Z0);
                xrb.s0.setAlpha(alpha2);
                rectF.set(s12Var.u0, s12Var.t0 + Y0, getMeasuredWidth() - s12Var.u0, hl.M(f6) + s12Var.t0 + Y0);
            }
            if (s12Var.v2.g()) {
                xrb.s0.setColor(s12Var.v2.getCustomActionBarBackground());
                xrb.s0.setAlpha(alpha2);
                int Y02 = s12Var.Y0(0);
                if (!z) {
                    Y02 += hl.m;
                }
                rectF.set(s12Var.u0, (hl.M(12.0f) + s12Var.t0 + Y0) * f5, getMeasuredWidth() - s12Var.u0, hl.M(12.0f) + Y02);
                canvas.save();
                canvas.drawRect(rectF, xrb.s0);
                canvas.restore();
            }
            if ((p02Var == null || p02Var.getAlpha() != f3) && f5 != 0.0f) {
                int M6 = hl.M(36.0f);
                rectF.set((getMeasuredWidth() - M6) / 2, M5, (getMeasuredWidth() + M6) / 2, hl.M(4.0f) + M5);
                if (j == 2) {
                    v0 = 536870912;
                    f7 = f5;
                } else if (s12Var.v2.g()) {
                    int customActionBarBackground = s12Var.v2.getCustomActionBarBackground();
                    if (fn2.h(customActionBarBackground) < 0.5d) {
                        i = -1;
                    } else {
                        i = -16777216;
                    }
                    v0 = fn2.f(0.5f, customActionBarBackground, i);
                    if (p02Var != null) {
                        alpha = p02Var.getAlpha();
                        f7 = f3 - alpha;
                    }
                    f7 = f3;
                } else {
                    v0 = xrb.v0(xrb.zj, s12Var.J0);
                    if (p02Var != null) {
                        alpha = p02Var.getAlpha();
                        f7 = f3 - alpha;
                    }
                    f7 = f3;
                }
                int alpha4 = Color.alpha(v0);
                xrb.s0.setColor(v0);
                xrb.s0.setAlpha((int) (k12Var2.getAlpha() * alpha4 * f7 * f5));
                canvas.drawRoundRect(rectF, hl.M(2.0f), hl.M(2.0f), xrb.s0);
            }
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        float f2;
        float f3;
        int i;
        int M;
        int M2;
        float f4;
        int i2;
        float f5;
        int i3;
        float f6;
        int M3;
        int M4;
        float f7;
        float f8;
        int Z0;
        boolean z;
        float f9;
        boolean drawChild;
        int v0;
        float alpha;
        k12 k12Var;
        s12 s12Var = this.r0;
        boolean z2 = s12Var.a2;
        q02 q02Var = s12Var.L2;
        jl0 jl0Var = s12Var.x2;
        p02 p02Var = s12Var.f3;
        x10 x10Var = s12Var.U2;
        if ((view instanceof k12) && view.getAlpha() > 0.0f) {
            canvas.save();
            canvas.translate(0.0f, s12Var.i4);
            int alpha2 = (int) (view.getAlpha() * 255.0f);
            k12 k12Var2 = (k12) view;
            int j2 = k12Var2.j();
            int M5 = hl.M(13.0f);
            if (p02Var != null) {
                i2 = hl.M(p02Var.getAlpha() * 26.0f);
            } else {
                i2 = 0;
            }
            int i4 = M5 + i2;
            if (q02Var != null) {
                f5 = q02Var.getAlpha() * q02Var.getMeasuredHeight();
            } else {
                f5 = 0.0f;
            }
            int i5 = i4 + ((int) f5);
            if (k12Var2 == s12Var.v2) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            int Y0 = (s12Var.Y0(i3) - s12Var.t0) - i5;
            if (s12Var.B0 == 1 || s12Var.q3 != null) {
                Y0 = (int) (view.getTranslationY() + Y0);
            }
            int M6 = hl.M(20.0f) + Y0;
            int measuredHeight = getMeasuredHeight();
            int i6 = s12Var.t0;
            int M7 = hl.M(45.0f) + measuredHeight + i6;
            if (j2 != 0) {
                i6 = a.getCurrentActionBarHeight();
            }
            if (j2 == 2) {
                if (Y0 < i6) {
                    f8 = dp1.x(i6 - Y0, s12Var.t0, 1.0f, 0.0f);
                    f6 = 0.0f;
                } else {
                    f6 = 0.0f;
                    f8 = 1.0f;
                }
            } else {
                f6 = 0.0f;
                if (s12Var.t0 + Y0 < i6) {
                    float f10 = i5;
                    if (k12Var2 == s12Var.i2) {
                        M3 = hl.M(11.0f);
                    } else {
                        if (k12Var2 == s12Var.g2) {
                            M4 = hl.M(3.0f);
                        } else if (k12Var2 == s12Var.h2) {
                            M4 = hl.M(3.0f);
                        } else {
                            M3 = hl.M(4.0f);
                        }
                        f7 = f10 - M4;
                        float min = Math.min(1.0f, ((i6 - Y0) - s12Var.t0) / f7);
                        int i7 = (int) ((i6 - f7) * min);
                        Y0 -= i7;
                        M6 -= i7;
                        M7 += i7;
                        f8 = 1.0f - min;
                    }
                    f7 = f10 + M3;
                    float min2 = Math.min(1.0f, ((i6 - Y0) - s12Var.t0) / f7);
                    int i72 = (int) ((i6 - f7) * min2);
                    Y0 -= i72;
                    M6 -= i72;
                    M7 += i72;
                    f8 = 1.0f - min2;
                }
                f8 = 1.0f;
            }
            if (!z2) {
                int i8 = hl.m;
                Y0 += i8;
                M6 += i8;
                M7 -= i8;
            }
            int i9 = M7;
            if (s12Var.v2.h()) {
                Z0 = s12Var.v2.getCustomBackground();
            } else {
                Z0 = s12Var.Z0(true);
            }
            k12 k12Var3 = s12Var.v2;
            j62 j62Var = s12Var.k2;
            if (k12Var3 != j62Var && (k12Var = s12Var.w2) != j62Var && (k12Var3 != s12Var.d2 || k12Var != null)) {
                z = true;
            } else {
                z = false;
            }
            RectF rectF = this.n0;
            if (z) {
                s12Var.s0.setAlpha(alpha2);
                f9 = 24.0f;
                s12Var.s0.setBounds(0, Y0, getMeasuredWidth(), i9);
                s12Var.s0.draw(canvas);
                if (j2 == 2) {
                    xrb.s0.setColor(Z0);
                    xrb.s0.setAlpha(alpha2);
                    rectF.set(s12Var.u0, s12Var.t0 + Y0, getMeasuredWidth() - s12Var.u0, hl.M(24.0f) + s12Var.t0 + Y0);
                }
            } else {
                f9 = 24.0f;
            }
            k12Var2.F(((s12Var.t0 + Y0) - view.getTop()) - view.getTranslationY(), f8);
            if (view != s12Var.e2 && view != s12Var.m2 && view != s12Var.f2) {
                canvas.save();
                drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
            } else {
                drawChild = super.drawChild(canvas, view, j);
            }
            if (z) {
                if (f8 != 1.0f && j2 != 2) {
                    xrb.s0.setColor(Z0);
                    xrb.s0.setAlpha(alpha2);
                    rectF.set(s12Var.u0, s12Var.t0 + Y0, getMeasuredWidth() - s12Var.u0, hl.M(f9) + s12Var.t0 + Y0);
                }
                if ((p02Var == null || p02Var.getAlpha() != 1.0f) && f8 != f6) {
                    int M8 = hl.M(36.0f);
                    rectF.set((getMeasuredWidth() - M8) / 2, M6, (getMeasuredWidth() + M8) / 2, hl.M(4.0f) + M6);
                    if (j2 == 2) {
                        v0 = 536870912;
                        alpha = f8;
                    } else {
                        v0 = xrb.v0(xrb.zj, s12Var.J0);
                        if (p02Var == null) {
                            alpha = 1.0f;
                        } else {
                            alpha = 1.0f - p02Var.getAlpha();
                        }
                    }
                    int alpha3 = Color.alpha(v0);
                    xrb.s0.setColor(v0);
                    xrb.s0.setAlpha((int) (view.getAlpha() * alpha3 * alpha * f8));
                    canvas.drawRoundRect(rectF, hl.M(2.0f), hl.M(2.0f), xrb.s0);
                }
            }
            canvas.restore();
            return drawChild;
        } else if (view == x10Var) {
            float alpha4 = x10Var.getAlpha();
            if (alpha4 <= 0.0f) {
                return false;
            }
            if (alpha4 >= 1.0f) {
                return super.drawChild(canvas, view, j);
            }
            canvas.save();
            float x = x10Var.getX();
            k12 k12Var4 = s12Var.v2;
            if (k12Var4 != null) {
                int j3 = k12Var4.j();
                int M9 = hl.M(13.0f);
                if (p02Var != null) {
                    f2 = p02Var.getAlpha();
                } else {
                    f2 = 0.0f;
                }
                int M10 = M9 + ((int) (f2 * hl.M(26.0f)));
                if (q02Var != null) {
                    f3 = q02Var.getAlpha() * q02Var.getMeasuredHeight();
                } else {
                    f3 = 0.0f;
                }
                int i10 = M10 + ((int) f3);
                int Y02 = (s12Var.Y0(0) - s12Var.t0) - i10;
                if (s12Var.B0 == 1 || s12Var.q3 != null) {
                    Y02 = (int) (k12Var4.getTranslationY() + Y02);
                }
                int M11 = hl.M(20.0f) + Y02;
                if (j3 != 0) {
                    i = a.getCurrentActionBarHeight();
                } else {
                    i = s12Var.t0;
                }
                if (j3 != 2 && Y02 + s12Var.t0 < i) {
                    float f11 = i10;
                    if (k12Var4 == s12Var.i2) {
                        M = hl.M(11.0f);
                    } else {
                        if (k12Var4 == s12Var.g2) {
                            M2 = hl.M(3.0f);
                        } else if (k12Var4 == s12Var.h2) {
                            M2 = hl.M(3.0f);
                        } else {
                            M = hl.M(4.0f);
                        }
                        f4 = f11 - M2;
                        M11 -= (int) (x10Var.getAlpha() * ((i - f4) + hl.m));
                    }
                    f4 = f11 + M;
                    M11 -= (int) (x10Var.getAlpha() * ((i - f4) + hl.m));
                }
                if (!z2) {
                    M11 += hl.m;
                }
                f = M11;
            } else {
                f = 0.0f;
            }
            canvas.clipRect(x, f, x10Var.getX() + x10Var.getWidth(), x10Var.getY() + x10Var.getHeight());
            boolean drawChild2 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild2;
        } else if ((view instanceof a34) && jl0Var != null) {
            canvas.save();
            jl0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
            canvas.clipPath(jl0Var.m());
            jl0Var.draw(canvas);
            boolean drawChild3 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild3;
        } else {
            return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e12 e12Var = this.q0;
        e12Var.b = this;
        e12Var.c();
        s12 s12Var = this.r0;
        s12Var.B2.setAdjustPanLayoutHelper(e12Var);
        s12Var.M2.setAdjustPanLayoutHelper(e12Var);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.q0.d();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float f;
        s12 s12Var = this.r0;
        int[] iArr = s12Var.Y3;
        if (s12Var.v2.o(motionEvent)) {
            return true;
        }
        if (motionEvent.getAction() == 0) {
            int i = 0;
            if (iArr[0] != 0) {
                float y = motionEvent.getY();
                q02 q02Var = s12Var.L2;
                int i2 = iArr[0] - (s12Var.t0 << 1);
                int M = hl.M(13.0f);
                p02 p02Var = s12Var.f3;
                if (p02Var != null) {
                    i = hl.M(p02Var.getAlpha() * 26.0f);
                }
                int i3 = i2 - (M + i);
                if (q02Var != null) {
                    f = q02Var.getAlpha() * q02Var.getMeasuredHeight();
                } else {
                    f = 0.0f;
                }
                int M2 = hl.M(20.0f) + (i3 - ((int) f));
                if (!s12Var.a2) {
                    M2 += hl.m;
                }
                if (y < M2 && s12Var.U2.getAlpha() == 0.0f) {
                    s12Var.m0();
                    return true;
                }
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean r20, int r21, int r22, int r23, int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f12.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size;
        int i3;
        float f;
        h72 h72Var;
        h72 h72Var2;
        int X0;
        int i4;
        int i5;
        f12 f12Var = this;
        s12 s12Var = f12Var.r0;
        r7 r7Var = s12Var.X2;
        boolean z = s12Var.a2;
        if (f12Var.getLayoutParams().height > 0) {
            size = f12Var.getLayoutParams().height;
        } else {
            size = View.MeasureSpec.getSize(i2);
        }
        if (!z) {
            f12Var.o0 = true;
            int i6 = s12Var.u0;
            f12Var.setPadding(i6, 0, i6, 0);
            f12Var.o0 = false;
        }
        int size2 = View.MeasureSpec.getSize(i) - (s12Var.u0 << 1);
        if (hl.P1()) {
            r7Var.setAdditionalYOffset(-hl.M(3.0f));
        } else {
            Point point = hl.q;
            if (point.x > point.y) {
                r7Var.setAdditionalYOffset(0);
            } else {
                r7Var.setAdditionalYOffset(-hl.M(3.0f));
            }
        }
        ((FrameLayout.LayoutParams) s12Var.c3.getLayoutParams()).height = a.getCurrentActionBarHeight();
        f12Var.o0 = true;
        int min = (int) (size2 / Math.min(4.5f, s12Var.x3.b()));
        if (s12Var.V3 != min) {
            s12Var.V3 = min;
            hl.d3(new io1(f12Var, (byte) 19));
        }
        f12Var.o0 = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        f12Var.setMeasuredDimension(size3, size4);
        int i7 = s12Var.u0;
        w02 w02Var = s12Var.M2;
        u02 u02Var = s12Var.B2;
        int i8 = size3 - (i7 << 1);
        if (!u02Var.O && hl.M(20.0f) >= 0 && !u02Var.e && !u02Var.P) {
            f12Var.o0 = true;
            u02Var.j();
            f12Var.o0 = false;
        }
        if (!w02Var.O && hl.M(20.0f) >= 0 && !w02Var.e && !w02Var.P) {
            f12Var.o0 = true;
            w02Var.j();
            f12Var.o0 = false;
        }
        if (s12Var.g2 != null && hl.M(20.0f) >= 0) {
            h72 h72Var3 = s12Var.g2;
            if (!h72Var3.H && !h72Var3.b1 && !h72Var3.g1 && !h72Var3.i1) {
                f12Var.o0 = true;
                h72Var3.a0();
                f12Var.o0 = false;
            }
        }
        if (s12Var.h2 != null && hl.M(20.0f) >= 0) {
            h72 h72Var4 = s12Var.h2;
            if (!h72Var4.H && !h72Var4.b1 && !h72Var4.g1 && !h72Var4.i1) {
                f12Var.o0 = true;
                h72Var4.a0();
                f12Var.o0 = false;
            }
        }
        if (hl.M(20.0f) >= 0) {
            if (s12Var.d) {
                k12 k12Var = s12Var.v2;
                h72 h72Var5 = s12Var.g2;
                if (k12Var == h72Var5 && h72Var5.F != null && h72Var5.i1) {
                    X0 = hl.M(120.0f);
                } else {
                    h72 h72Var6 = s12Var.h2;
                    if (k12Var == h72Var6 && h72Var6.F != null && h72Var6.i1) {
                        X0 = hl.M(120.0f);
                    } else {
                        X0 = 0;
                    }
                }
            } else {
                X0 = s12Var.X0();
            }
            WeakHashMap weakHashMap = hlc.a;
            a7d a = alc.a(f12Var);
            if (a != null) {
                i4 = a.a.f(8).d;
            } else {
                i4 = 0;
            }
            a7d a2 = alc.a(f12Var);
            if (a2 != null) {
                int i9 = a2.a.f(527).d;
            }
            if (i4 > 0) {
                i5 = 0;
            } else {
                i5 = hl.n;
            }
            int max = Math.max(i5, X0);
            f12Var.o0 = true;
            k12 k12Var2 = s12Var.v2;
            if (k12Var2.f) {
                k12Var2.e = hl.M(62.0f) + max;
                s12Var.v2.C(i8, size4);
            } else {
                k12Var2.e = hl.n;
                k12Var2.C(i8, size4 - X0);
            }
            k12 k12Var3 = s12Var.w2;
            if (k12Var3 != null) {
                if (k12Var3.f) {
                    k12Var3.e = hl.M(62.0f) + max;
                    s12Var.w2.C(i8, size4);
                } else {
                    k12Var3.e = hl.n;
                    k12Var3.C(i8, size4 - X0);
                }
            }
            f12Var.o0 = false;
        }
        int childCount = f12Var.getChildCount();
        int i10 = 0;
        while (i10 < childCount) {
            int i11 = i10;
            View childAt = f12Var.getChildAt(i11);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (childAt == s12Var.s3) {
                    i3 = i11;
                    f12Var.measureChildWithMargins(childAt, i, 0, makeMeasureSpec, 0);
                } else {
                    i3 = i11;
                    int i12 = hl.m;
                    int i13 = hl.n;
                    if (childAt instanceof k12) {
                        k12 k12Var4 = (k12) childAt;
                        if (k12Var4.h) {
                            i12 = 0;
                        }
                        if (k12Var4.f) {
                            i13 = 0;
                        }
                    }
                    if (!u02Var.l(childAt) && !w02Var.l(childAt) && (((h72Var = s12Var.g2) == null || childAt != h72Var.F) && ((h72Var2 = s12Var.h2) == null || childAt != h72Var2.F))) {
                        measureChildWithMargins(childAt, i, 0, makeMeasureSpec, i12 + i13);
                    } else if (z) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + size4, 1073741824));
                    } else if (!hl.E && !hl.P1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (hl.P1()) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i8, 1073741824);
                        if (hl.P1()) {
                            f = 200.0f;
                        } else {
                            f = 320.0f;
                        }
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.min(hl.M(f), getPaddingTop() + (size4 - hl.m)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size4 - hl.m), 1073741824));
                    }
                }
            } else {
                i3 = i11;
            }
            i10 = i3 + 1;
            f12Var = this;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        int i5;
        WindowInsets rootWindowInsets;
        super.onSizeChanged(i, i2, i3, i4);
        int i6 = 0;
        if (Build.VERSION.SDK_INT >= 31 && (rootWindowInsets = getRootWindowInsets()) != null) {
            RoundedCorner roundedCorner = rootWindowInsets.getRoundedCorner(3);
            RoundedCorner roundedCorner2 = rootWindowInsets.getRoundedCorner(2);
            if (roundedCorner == null) {
                i5 = 0;
            } else {
                i5 = roundedCorner.getRadius();
            }
            if (roundedCorner2 != null) {
                i6 = roundedCorner2.getRadius();
            }
        } else {
            i5 = 0;
        }
        jl0 jl0Var = this.r0.x2;
        if (jl0Var != null) {
            jl0Var.u(hl.M(29.0f), hl.M(29.0f), i6, i5, true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        s12 s12Var = this.r0;
        if (!s12Var.v2.o(motionEvent)) {
            if (!s12Var.J && super.onTouchEvent(motionEvent)) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final void requestLayout() {
        if (this.o0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setTranslationY(float f) {
        s12 s12Var = this.r0;
        p02 p02Var = s12Var.u3;
        float f2 = f + s12Var.i4;
        byte b = s12Var.B0;
        if (b == 0) {
            this.p0 = f2;
        }
        if (b == 1) {
            int i = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            k12 k12Var = s12Var.v2;
            if (i < 0) {
                k12Var.setTranslationY(f2);
                if (s12Var.N2 != 0 || s12Var.Q2) {
                    s12Var.f3.setTranslationY((s12Var.m3 + f2) - s12Var.i4);
                }
                p02Var.setTranslationY(0.0f);
                f2 = 0.0f;
            } else {
                k12Var.setTranslationY(0.0f);
                p02Var.setTranslationY(((f2 / this.p0) * p02Var.getMeasuredHeight()) + (-f2));
            }
            s12Var.b.invalidate();
        }
        super.setTranslationY((f2 - s12Var.i4) + s12Var.s2);
        if (s12Var.B0 != 1) {
            s12Var.v2.m(s12Var.i4);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
    }

    @Override
    public final void H(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
    }
}
