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
public final class b22 extends rpa {
    public int m0;
    public final RectF n0;
    public boolean o0;
    public float p0;
    public final a22 q0;
    public final o22 r0;

    public b22(o22 o22Var, Context context) {
        super(context, null);
        this.r0 = o22Var;
        this.n0 = new RectF();
        this.q0 = new a22(this, this);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        int L;
        int L2;
        float f4;
        float f5;
        int Z0;
        float f6;
        int v0;
        float alpha;
        float f7;
        int i;
        g22 g22Var;
        canvas.save();
        o22 o22Var = this.r0;
        g22 g22Var2 = o22Var.v2;
        f72 f72Var = o22Var.k2;
        if ((g22Var2 == f72Var || (g22Var = o22Var.w2) == f72Var || (g22Var2 == o22Var.d2 && g22Var == null)) && g22Var2 != null) {
            canvas.save();
            float f8 = o22Var.i4;
            boolean z = o22Var.a2;
            m12 m12Var = o22Var.L2;
            l12 l12Var = o22Var.f3;
            canvas.translate(0.0f, f8);
            int alpha2 = (int) (g22Var2.getAlpha() * 255.0f);
            int j = g22Var2.j();
            int L3 = hm.L(13.0f);
            if (l12Var != null) {
                f = l12Var.getAlpha();
            } else {
                f = 0.0f;
            }
            int L4 = L3 + ((int) (f * hm.L(26.0f)));
            if (m12Var != null) {
                f2 = m12Var.getAlpha() * m12Var.getMeasuredHeight();
            } else {
                f2 = 0.0f;
            }
            int i2 = L4 + ((int) f2);
            int Y0 = (o22Var.Y0(0) - o22Var.t0) - i2;
            if (o22Var.B0 == 1 || o22Var.q3 != null) {
                Y0 = (int) (g22Var2.getTranslationY() + Y0);
            }
            int L5 = hm.L(20.0f) + Y0;
            getMeasuredHeight();
            int i3 = o22Var.t0;
            if (j != 0) {
                i3 = a.getCurrentActionBarHeight();
            }
            if (j == 2) {
                if (Y0 < i3) {
                    f5 = bq1.x(i3 - Y0, o22Var.t0, 1.0f, 0.0f);
                    f3 = 1.0f;
                } else {
                    f5 = 1.0f;
                    f3 = 1.0f;
                }
            } else {
                float f9 = i2;
                f3 = 1.0f;
                if (g22Var2 == o22Var.i2) {
                    L = hm.L(11.0f);
                } else {
                    if (g22Var2 == o22Var.g2) {
                        L2 = hm.L(3.0f);
                    } else if (g22Var2 == o22Var.h2) {
                        L2 = hm.L(3.0f);
                    } else {
                        L = hm.L(4.0f);
                    }
                    f4 = f9 - L2;
                    float alpha3 = o22Var.U2.getAlpha();
                    int i4 = (int) (((i3 - f4) + hm.m) * alpha3);
                    Y0 -= i4;
                    L5 -= i4;
                    f5 = 1.0f - alpha3;
                }
                f4 = f9 + L;
                float alpha32 = o22Var.U2.getAlpha();
                int i42 = (int) (((i3 - f4) + hm.m) * alpha32);
                Y0 -= i42;
                L5 -= i42;
                f5 = 1.0f - alpha32;
            }
            if (!z) {
                int i5 = hm.m;
                Y0 += i5;
                L5 += i5;
            }
            if (o22Var.v2.h()) {
                Z0 = o22Var.v2.getCustomBackground();
            } else {
                Z0 = o22Var.Z0(true);
            }
            o22Var.s0.setAlpha(alpha2);
            o22Var.s0.setBounds(0, Y0, getMeasuredWidth(), hm.L(45.0f) + getMeasuredHeight() + o22Var.t0);
            o22Var.s0.draw(canvas);
            RectF rectF = this.n0;
            if (j == 2) {
                brb.s0.setColor(Z0);
                brb.s0.setAlpha(alpha2);
                f6 = 24.0f;
                rectF.set(o22Var.u0, o22Var.t0 + Y0, getMeasuredWidth() - o22Var.u0, hm.L(24.0f) + o22Var.t0 + Y0);
            } else {
                f6 = 24.0f;
            }
            if ((f5 != f3 && j != 2) || o22Var.v2.g()) {
                Paint paint = brb.s0;
                if (o22Var.v2.g()) {
                    Z0 = o22Var.v2.getCustomActionBarBackground();
                }
                paint.setColor(Z0);
                brb.s0.setAlpha(alpha2);
                rectF.set(o22Var.u0, o22Var.t0 + Y0, getMeasuredWidth() - o22Var.u0, hm.L(f6) + o22Var.t0 + Y0);
            }
            if (o22Var.v2.g()) {
                brb.s0.setColor(o22Var.v2.getCustomActionBarBackground());
                brb.s0.setAlpha(alpha2);
                int Y02 = o22Var.Y0(0);
                if (!z) {
                    Y02 += hm.m;
                }
                rectF.set(o22Var.u0, (hm.L(12.0f) + o22Var.t0 + Y0) * f5, getMeasuredWidth() - o22Var.u0, hm.L(12.0f) + Y02);
                canvas.save();
                canvas.drawRect(rectF, brb.s0);
                canvas.restore();
            }
            if ((l12Var == null || l12Var.getAlpha() != f3) && f5 != 0.0f) {
                int L6 = hm.L(36.0f);
                rectF.set((getMeasuredWidth() - L6) / 2, L5, (getMeasuredWidth() + L6) / 2, hm.L(4.0f) + L5);
                if (j == 2) {
                    v0 = 536870912;
                    f7 = f5;
                } else if (o22Var.v2.g()) {
                    int customActionBarBackground = o22Var.v2.getCustomActionBarBackground();
                    if (co2.h(customActionBarBackground) < 0.5d) {
                        i = -1;
                    } else {
                        i = -16777216;
                    }
                    v0 = co2.f(0.5f, customActionBarBackground, i);
                    if (l12Var != null) {
                        alpha = l12Var.getAlpha();
                        f7 = f3 - alpha;
                    }
                    f7 = f3;
                } else {
                    v0 = brb.v0(brb.zj, o22Var.J0);
                    if (l12Var != null) {
                        alpha = l12Var.getAlpha();
                        f7 = f3 - alpha;
                    }
                    f7 = f3;
                }
                int alpha4 = Color.alpha(v0);
                brb.s0.setColor(v0);
                brb.s0.setAlpha((int) (g22Var2.getAlpha() * alpha4 * f7 * f5));
                canvas.drawRoundRect(rectF, hm.L(2.0f), hm.L(2.0f), brb.s0);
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
        int L;
        int L2;
        float f4;
        int i2;
        float f5;
        int i3;
        float f6;
        int L3;
        int L4;
        float f7;
        float f8;
        int Z0;
        boolean z;
        float f9;
        boolean drawChild;
        int v0;
        float alpha;
        g22 g22Var;
        o22 o22Var = this.r0;
        boolean z2 = o22Var.a2;
        m12 m12Var = o22Var.L2;
        jm0 jm0Var = o22Var.x2;
        l12 l12Var = o22Var.f3;
        x20 x20Var = o22Var.U2;
        if ((view instanceof g22) && view.getAlpha() > 0.0f) {
            canvas.save();
            canvas.translate(0.0f, o22Var.i4);
            int alpha2 = (int) (view.getAlpha() * 255.0f);
            g22 g22Var2 = (g22) view;
            int j2 = g22Var2.j();
            int L5 = hm.L(13.0f);
            if (l12Var != null) {
                i2 = hm.L(l12Var.getAlpha() * 26.0f);
            } else {
                i2 = 0;
            }
            int i4 = L5 + i2;
            if (m12Var != null) {
                f5 = m12Var.getAlpha() * m12Var.getMeasuredHeight();
            } else {
                f5 = 0.0f;
            }
            int i5 = i4 + ((int) f5);
            if (g22Var2 == o22Var.v2) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            int Y0 = (o22Var.Y0(i3) - o22Var.t0) - i5;
            if (o22Var.B0 == 1 || o22Var.q3 != null) {
                Y0 = (int) (view.getTranslationY() + Y0);
            }
            int L6 = hm.L(20.0f) + Y0;
            int measuredHeight = getMeasuredHeight();
            int i6 = o22Var.t0;
            int L7 = hm.L(45.0f) + measuredHeight + i6;
            if (j2 != 0) {
                i6 = a.getCurrentActionBarHeight();
            }
            if (j2 == 2) {
                if (Y0 < i6) {
                    f8 = bq1.x(i6 - Y0, o22Var.t0, 1.0f, 0.0f);
                    f6 = 0.0f;
                } else {
                    f6 = 0.0f;
                    f8 = 1.0f;
                }
            } else {
                f6 = 0.0f;
                if (o22Var.t0 + Y0 < i6) {
                    float f10 = i5;
                    if (g22Var2 == o22Var.i2) {
                        L3 = hm.L(11.0f);
                    } else {
                        if (g22Var2 == o22Var.g2) {
                            L4 = hm.L(3.0f);
                        } else if (g22Var2 == o22Var.h2) {
                            L4 = hm.L(3.0f);
                        } else {
                            L3 = hm.L(4.0f);
                        }
                        f7 = f10 - L4;
                        float min = Math.min(1.0f, ((i6 - Y0) - o22Var.t0) / f7);
                        int i7 = (int) ((i6 - f7) * min);
                        Y0 -= i7;
                        L6 -= i7;
                        L7 += i7;
                        f8 = 1.0f - min;
                    }
                    f7 = f10 + L3;
                    float min2 = Math.min(1.0f, ((i6 - Y0) - o22Var.t0) / f7);
                    int i72 = (int) ((i6 - f7) * min2);
                    Y0 -= i72;
                    L6 -= i72;
                    L7 += i72;
                    f8 = 1.0f - min2;
                }
                f8 = 1.0f;
            }
            if (!z2) {
                int i8 = hm.m;
                Y0 += i8;
                L6 += i8;
                L7 -= i8;
            }
            int i9 = L7;
            if (o22Var.v2.h()) {
                Z0 = o22Var.v2.getCustomBackground();
            } else {
                Z0 = o22Var.Z0(true);
            }
            g22 g22Var3 = o22Var.v2;
            f72 f72Var = o22Var.k2;
            if (g22Var3 != f72Var && (g22Var = o22Var.w2) != f72Var && (g22Var3 != o22Var.d2 || g22Var != null)) {
                z = true;
            } else {
                z = false;
            }
            RectF rectF = this.n0;
            if (z) {
                o22Var.s0.setAlpha(alpha2);
                f9 = 24.0f;
                o22Var.s0.setBounds(0, Y0, getMeasuredWidth(), i9);
                o22Var.s0.draw(canvas);
                if (j2 == 2) {
                    brb.s0.setColor(Z0);
                    brb.s0.setAlpha(alpha2);
                    rectF.set(o22Var.u0, o22Var.t0 + Y0, getMeasuredWidth() - o22Var.u0, hm.L(24.0f) + o22Var.t0 + Y0);
                }
            } else {
                f9 = 24.0f;
            }
            g22Var2.F(((o22Var.t0 + Y0) - view.getTop()) - view.getTranslationY(), f8);
            if (view != o22Var.e2 && view != o22Var.m2 && view != o22Var.f2) {
                canvas.save();
                drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
            } else {
                drawChild = super.drawChild(canvas, view, j);
            }
            if (z) {
                if (f8 != 1.0f && j2 != 2) {
                    brb.s0.setColor(Z0);
                    brb.s0.setAlpha(alpha2);
                    rectF.set(o22Var.u0, o22Var.t0 + Y0, getMeasuredWidth() - o22Var.u0, hm.L(f9) + o22Var.t0 + Y0);
                }
                if ((l12Var == null || l12Var.getAlpha() != 1.0f) && f8 != f6) {
                    int L8 = hm.L(36.0f);
                    rectF.set((getMeasuredWidth() - L8) / 2, L6, (getMeasuredWidth() + L8) / 2, hm.L(4.0f) + L6);
                    if (j2 == 2) {
                        v0 = 536870912;
                        alpha = f8;
                    } else {
                        v0 = brb.v0(brb.zj, o22Var.J0);
                        if (l12Var == null) {
                            alpha = 1.0f;
                        } else {
                            alpha = 1.0f - l12Var.getAlpha();
                        }
                    }
                    int alpha3 = Color.alpha(v0);
                    brb.s0.setColor(v0);
                    brb.s0.setAlpha((int) (view.getAlpha() * alpha3 * alpha * f8));
                    canvas.drawRoundRect(rectF, hm.L(2.0f), hm.L(2.0f), brb.s0);
                }
            }
            canvas.restore();
            return drawChild;
        } else if (view == x20Var) {
            float alpha4 = x20Var.getAlpha();
            if (alpha4 <= 0.0f) {
                return false;
            }
            if (alpha4 >= 1.0f) {
                return super.drawChild(canvas, view, j);
            }
            canvas.save();
            float x = x20Var.getX();
            g22 g22Var4 = o22Var.v2;
            if (g22Var4 != null) {
                int j3 = g22Var4.j();
                int L9 = hm.L(13.0f);
                if (l12Var != null) {
                    f2 = l12Var.getAlpha();
                } else {
                    f2 = 0.0f;
                }
                int L10 = L9 + ((int) (f2 * hm.L(26.0f)));
                if (m12Var != null) {
                    f3 = m12Var.getAlpha() * m12Var.getMeasuredHeight();
                } else {
                    f3 = 0.0f;
                }
                int i10 = L10 + ((int) f3);
                int Y02 = (o22Var.Y0(0) - o22Var.t0) - i10;
                if (o22Var.B0 == 1 || o22Var.q3 != null) {
                    Y02 = (int) (g22Var4.getTranslationY() + Y02);
                }
                int L11 = hm.L(20.0f) + Y02;
                if (j3 != 0) {
                    i = a.getCurrentActionBarHeight();
                } else {
                    i = o22Var.t0;
                }
                if (j3 != 2 && Y02 + o22Var.t0 < i) {
                    float f11 = i10;
                    if (g22Var4 == o22Var.i2) {
                        L = hm.L(11.0f);
                    } else {
                        if (g22Var4 == o22Var.g2) {
                            L2 = hm.L(3.0f);
                        } else if (g22Var4 == o22Var.h2) {
                            L2 = hm.L(3.0f);
                        } else {
                            L = hm.L(4.0f);
                        }
                        f4 = f11 - L2;
                        L11 -= (int) (x20Var.getAlpha() * ((i - f4) + hm.m));
                    }
                    f4 = f11 + L;
                    L11 -= (int) (x20Var.getAlpha() * ((i - f4) + hm.m));
                }
                if (!z2) {
                    L11 += hm.m;
                }
                f = L11;
            } else {
                f = 0.0f;
            }
            canvas.clipRect(x, f, x20Var.getX() + x20Var.getWidth(), x20Var.getY() + x20Var.getHeight());
            boolean drawChild2 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild2;
        } else if ((view instanceof t34) && jm0Var != null) {
            canvas.save();
            jm0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
            canvas.clipPath(jm0Var.m());
            jm0Var.draw(canvas);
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
        a22 a22Var = this.q0;
        a22Var.b = this;
        a22Var.c();
        o22 o22Var = this.r0;
        o22Var.B2.setAdjustPanLayoutHelper(a22Var);
        o22Var.M2.setAdjustPanLayoutHelper(a22Var);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.q0.d();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float f;
        o22 o22Var = this.r0;
        int[] iArr = o22Var.Y3;
        if (o22Var.v2.o(motionEvent)) {
            return true;
        }
        if (motionEvent.getAction() == 0) {
            int i = 0;
            if (iArr[0] != 0) {
                float y = motionEvent.getY();
                m12 m12Var = o22Var.L2;
                int i2 = iArr[0] - (o22Var.t0 << 1);
                int L = hm.L(13.0f);
                l12 l12Var = o22Var.f3;
                if (l12Var != null) {
                    i = hm.L(l12Var.getAlpha() * 26.0f);
                }
                int i3 = i2 - (L + i);
                if (m12Var != null) {
                    f = m12Var.getAlpha() * m12Var.getMeasuredHeight();
                } else {
                    f = 0.0f;
                }
                int L2 = hm.L(20.0f) + (i3 - ((int) f));
                if (!o22Var.a2) {
                    L2 += hm.m;
                }
                if (y < L2 && o22Var.U2.getAlpha() == 0.0f) {
                    o22Var.m0();
                    return true;
                }
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean r20, int r21, int r22, int r23, int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b22.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size;
        int i3;
        float f;
        d82 d82Var;
        d82 d82Var2;
        int X0;
        int i4;
        int i5;
        b22 b22Var = this;
        o22 o22Var = b22Var.r0;
        r7 r7Var = o22Var.X2;
        boolean z = o22Var.a2;
        if (b22Var.getLayoutParams().height > 0) {
            size = b22Var.getLayoutParams().height;
        } else {
            size = View.MeasureSpec.getSize(i2);
        }
        if (!z) {
            b22Var.o0 = true;
            int i6 = o22Var.u0;
            b22Var.setPadding(i6, 0, i6, 0);
            b22Var.o0 = false;
        }
        int size2 = View.MeasureSpec.getSize(i) - (o22Var.u0 << 1);
        if (hm.O1()) {
            r7Var.setAdditionalYOffset(-hm.L(3.0f));
        } else {
            Point point = hm.q;
            if (point.x > point.y) {
                r7Var.setAdditionalYOffset(0);
            } else {
                r7Var.setAdditionalYOffset(-hm.L(3.0f));
            }
        }
        ((FrameLayout.LayoutParams) o22Var.c3.getLayoutParams()).height = a.getCurrentActionBarHeight();
        b22Var.o0 = true;
        int min = (int) (size2 / Math.min(4.5f, o22Var.x3.b()));
        if (o22Var.V3 != min) {
            o22Var.V3 = min;
            hm.c3(new zo1(b22Var, (byte) 21));
        }
        b22Var.o0 = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        b22Var.setMeasuredDimension(size3, size4);
        int i7 = o22Var.u0;
        s12 s12Var = o22Var.M2;
        q12 q12Var = o22Var.B2;
        int i8 = size3 - (i7 << 1);
        if (!q12Var.O && hm.L(20.0f) >= 0 && !q12Var.e && !q12Var.P) {
            b22Var.o0 = true;
            q12Var.j();
            b22Var.o0 = false;
        }
        if (!s12Var.O && hm.L(20.0f) >= 0 && !s12Var.e && !s12Var.P) {
            b22Var.o0 = true;
            s12Var.j();
            b22Var.o0 = false;
        }
        if (o22Var.g2 != null && hm.L(20.0f) >= 0) {
            d82 d82Var3 = o22Var.g2;
            if (!d82Var3.H && !d82Var3.b1 && !d82Var3.g1 && !d82Var3.i1) {
                b22Var.o0 = true;
                d82Var3.a0();
                b22Var.o0 = false;
            }
        }
        if (o22Var.h2 != null && hm.L(20.0f) >= 0) {
            d82 d82Var4 = o22Var.h2;
            if (!d82Var4.H && !d82Var4.b1 && !d82Var4.g1 && !d82Var4.i1) {
                b22Var.o0 = true;
                d82Var4.a0();
                b22Var.o0 = false;
            }
        }
        if (hm.L(20.0f) >= 0) {
            if (o22Var.d) {
                g22 g22Var = o22Var.v2;
                d82 d82Var5 = o22Var.g2;
                if (g22Var == d82Var5 && d82Var5.F != null && d82Var5.i1) {
                    X0 = hm.L(120.0f);
                } else {
                    d82 d82Var6 = o22Var.h2;
                    if (g22Var == d82Var6 && d82Var6.F != null && d82Var6.i1) {
                        X0 = hm.L(120.0f);
                    } else {
                        X0 = 0;
                    }
                }
            } else {
                X0 = o22Var.X0();
            }
            WeakHashMap weakHashMap = lkc.a;
            t5d a = ekc.a(b22Var);
            if (a != null) {
                i4 = a.a.f(8).d;
            } else {
                i4 = 0;
            }
            t5d a2 = ekc.a(b22Var);
            if (a2 != null) {
                int i9 = a2.a.f(527).d;
            }
            if (i4 > 0) {
                i5 = 0;
            } else {
                i5 = hm.n;
            }
            int max = Math.max(i5, X0);
            b22Var.o0 = true;
            g22 g22Var2 = o22Var.v2;
            if (g22Var2.f) {
                g22Var2.e = hm.L(62.0f) + max;
                o22Var.v2.C(i8, size4);
            } else {
                g22Var2.e = hm.n;
                g22Var2.C(i8, size4 - X0);
            }
            g22 g22Var3 = o22Var.w2;
            if (g22Var3 != null) {
                if (g22Var3.f) {
                    g22Var3.e = hm.L(62.0f) + max;
                    o22Var.w2.C(i8, size4);
                } else {
                    g22Var3.e = hm.n;
                    g22Var3.C(i8, size4 - X0);
                }
            }
            b22Var.o0 = false;
        }
        int childCount = b22Var.getChildCount();
        int i10 = 0;
        while (i10 < childCount) {
            int i11 = i10;
            View childAt = b22Var.getChildAt(i11);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (childAt == o22Var.s3) {
                    i3 = i11;
                    b22Var.measureChildWithMargins(childAt, i, 0, makeMeasureSpec, 0);
                } else {
                    i3 = i11;
                    int i12 = hm.m;
                    int i13 = hm.n;
                    if (childAt instanceof g22) {
                        g22 g22Var4 = (g22) childAt;
                        if (g22Var4.h) {
                            i12 = 0;
                        }
                        if (g22Var4.f) {
                            i13 = 0;
                        }
                    }
                    if (!q12Var.l(childAt) && !s12Var.l(childAt) && (((d82Var = o22Var.g2) == null || childAt != d82Var.F) && ((d82Var2 = o22Var.h2) == null || childAt != d82Var2.F))) {
                        measureChildWithMargins(childAt, i, 0, makeMeasureSpec, i12 + i13);
                    } else if (z) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + size4, 1073741824));
                    } else if (!hm.E && !hm.O1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (hm.O1()) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i8, 1073741824);
                        if (hm.O1()) {
                            f = 200.0f;
                        } else {
                            f = 320.0f;
                        }
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.min(hm.L(f), getPaddingTop() + (size4 - hm.m)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size4 - hm.m), 1073741824));
                    }
                }
            } else {
                i3 = i11;
            }
            i10 = i3 + 1;
            b22Var = this;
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
        jm0 jm0Var = this.r0.x2;
        if (jm0Var != null) {
            jm0Var.u(hm.L(29.0f), hm.L(29.0f), i6, i5, true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        o22 o22Var = this.r0;
        if (!o22Var.v2.o(motionEvent)) {
            if (!o22Var.J && super.onTouchEvent(motionEvent)) {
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
        o22 o22Var = this.r0;
        l12 l12Var = o22Var.u3;
        float f2 = f + o22Var.i4;
        byte b = o22Var.B0;
        if (b == 0) {
            this.p0 = f2;
        }
        if (b == 1) {
            int i = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            g22 g22Var = o22Var.v2;
            if (i < 0) {
                g22Var.setTranslationY(f2);
                if (o22Var.N2 != 0 || o22Var.Q2) {
                    o22Var.f3.setTranslationY((o22Var.m3 + f2) - o22Var.i4);
                }
                l12Var.setTranslationY(0.0f);
                f2 = 0.0f;
            } else {
                g22Var.setTranslationY(0.0f);
                l12Var.setTranslationY(((f2 / this.p0) * l12Var.getMeasuredHeight()) + (-f2));
            }
            o22Var.b.invalidate();
        }
        super.setTranslationY((f2 - o22Var.i4) + o22Var.s2);
        if (o22Var.B0 != 1) {
            o22Var.v2.m(o22Var.i4);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
    }

    @Override
    public final void H(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
    }
}
