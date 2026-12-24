package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
public final class j42 extends i6b {
    public int a0;
    public boolean b0;
    public float c0;
    public final Paint d0;
    public final a52 e0;

    public j42(a52 a52Var, Context context) {
        super(context, null);
        this.e0 = a52Var;
        this.d0 = new Paint();
    }

    @Override
    public final int J() {
        n00 n00Var = this.e0.W;
        int i = n00Var.g - n00Var.e;
        int i2 = 0;
        int max = Math.max(0, i);
        if (max >= cn.M(20.0f)) {
            i2 = max;
        }
        this.f = i2;
        return i2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        a52 a52Var;
        h8c h8cVar;
        float f;
        g14 g14Var;
        p94 p94Var;
        h8c h8cVar2;
        int max;
        p94 p94Var2;
        int measuredHeight;
        RectF rectF;
        int i;
        RectF rectF2;
        int i2;
        int i3;
        int i4;
        int i5;
        a52 a52Var2 = this.e0;
        int i6 = a52Var2.w;
        io0 io0Var = a52Var2.M1;
        h8c h8cVar3 = a52Var2.a;
        if (a52Var2.K1 != null) {
            p00 p00Var = a52Var2.i3;
            if (p00Var.x) {
                float M = cn.M(1.0f) + p00Var.u;
                a52Var2.e(p00Var.h, -p00Var.c, p00Var.i, M, canvas);
                if (p00Var.v > 0.0f) {
                    int M2 = cn.M(24.0f);
                    float f2 = M2;
                    a52Var2.e(p00Var.h, M, i4 + M2, p00Var.u + f2, canvas);
                    a52Var2.e(i5 - M2, M, p00Var.i, p00Var.u + f2, canvas);
                }
                canvas2 = canvas;
            } else {
                a52Var2.e(p00Var.h, -p00Var.c, p00Var.i, cn.M(45.0f) + p00Var.e, canvas);
                canvas2 = canvas;
            }
            a52Var = a52Var2;
            float f3 = 1.0f - a52Var.j4;
            c00 c00Var = a52Var.e4;
            p00 p00Var2 = a52Var.i3;
            int measuredWidth = getMeasuredWidth();
            int u0 = l8c.u0(l8c.rj, h8cVar3);
            if (a52Var.t4) {
                rectF = a52Var.r4;
            } else {
                rectF = null;
            }
            RectF rectF3 = c00Var.e;
            int i7 = c00Var.b;
            f = 0.0f;
            Paint paint = c00Var.d;
            int round = Math.round(p00Var2.u);
            if (rectF == null) {
                c00Var.b(canvas2, p00Var2, measuredWidth, round);
                i2 = u0;
                i3 = round;
                i = i7;
                h8cVar = h8cVar3;
                rectF2 = rectF3;
            } else {
                float f4 = round - i7;
                float f5 = measuredWidth;
                i = i7;
                RectF rectF4 = rectF;
                h8cVar = h8cVar3;
                rectF2 = rectF3;
                i2 = u0;
                i3 = round;
                c00Var.c(canvas2, p00Var2, measuredWidth, i3, 0.0f, f4, f5, rectF.top);
                canvas2 = canvas;
                c00Var.c(canvas2, p00Var2, measuredWidth, i3, 0.0f, rectF4.bottom, f5, dg9.w(45.0f, p00Var2.e, i7));
                c00Var.c(canvas2, p00Var2, measuredWidth, i3, 0.0f, rectF4.top, rectF4.left, rectF4.bottom);
                c00Var.c(canvas2, p00Var2, measuredWidth, i3, rectF4.right, rectF4.top, f5, rectF4.bottom);
            }
            int alpha = (int) (Color.alpha(i2) * f3 * p00Var2.v);
            if (alpha > 0) {
                float M3 = cn.M(20.0f) + (i3 - i);
                int M4 = cn.M(36.0f);
                rectF2.set((measuredWidth - M4) / 2.0f, M3, (measuredWidth + M4) / 2.0f, cn.M(4.0f) + M3);
                paint.setColor(i2);
                paint.setAlpha(alpha);
                canvas2.drawRoundRect(rectF2, cn.M(2.0f), cn.M(2.0f), paint);
            }
        } else {
            canvas2 = canvas;
            a52Var = a52Var2;
            h8cVar = h8cVar3;
            f = 0.0f;
        }
        super.dispatchDraw(canvas);
        if (io0Var != null && a52Var.K.w > 0) {
            g14 i0 = a52Var.i0();
            if (i0 != null && i0.e) {
                p94Var2 = i0.getEmojiView();
            } else {
                p94Var2 = null;
            }
            if (p94Var2 != null && ((!p94Var2.isLaidOut() || p94Var2.getHeight() <= 0) && (measuredHeight = (int) (getMeasuredHeight() - a52Var.d0)) < getMeasuredHeight())) {
                canvas2.save();
                io0Var.setBounds(i6, measuredHeight, getMeasuredWidth() - i6, getMeasuredHeight());
                canvas2.clipPath(io0Var.m());
                io0Var.draw(canvas2);
                canvas2.restore();
            }
        }
        int i8 = a52Var.W.e;
        if (io0Var != null && i8 > 0 && cn.T0(i8) > f) {
            int i9 = 0;
            while (i9 < 2) {
                if (i9 == 0) {
                    g14Var = a52Var.Q1;
                } else {
                    g14Var = a52Var.b2;
                }
                if (g14Var != null) {
                    p94Var = g14Var.getEmojiView();
                } else {
                    p94Var = null;
                }
                if (p94Var != null && p94Var.getVisibility() == 0 && (max = Math.max(getMeasuredHeight() - i8, (int) p94Var.getY())) < getMeasuredHeight()) {
                    h8cVar2 = h8cVar;
                    int q1 = l8c.q1(cn.T0(i8), l8c.u0(l8c.tf, h8cVar2));
                    Paint paint2 = this.d0;
                    paint2.setColor(q1);
                    canvas2.save();
                    io0Var.setBounds(i6, (int) p94Var.getY(), getMeasuredWidth() - i6, getMeasuredHeight());
                    canvas2.clipPath(io0Var.m());
                    canvas.drawRect(i6, max, getMeasuredWidth() - i6, getMeasuredHeight(), paint2);
                    canvas.restore();
                } else {
                    h8cVar2 = h8cVar;
                }
                i9++;
                canvas2 = canvas;
                h8cVar = h8cVar2;
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a52 a52Var = this.e0;
        int i = a52Var.w;
        v4b v4bVar = a52Var.k2;
        p00 p00Var = a52Var.i3;
        io0 io0Var = a52Var.M1;
        if (view instanceof o42) {
            if (view.getAlpha() > 0.0f) {
                if (p00Var.m) {
                    canvas.save();
                    a52Var.e4.a(canvas, p00Var);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
                return super.drawChild(canvas, view, j);
            }
            return false;
        } else if (view != a52Var.j2 && view != v4bVar) {
            if ((view instanceof p94) && io0Var != null) {
                canvas.save();
                io0Var.setBounds(i, (int) view.getY(), getMeasuredWidth() - i, getMeasuredHeight());
                canvas.clipPath(io0Var.m());
                io0Var.draw(canvas);
                boolean drawChild2 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild2;
            }
            return super.drawChild(canvas, view, j);
        } else {
            float alpha = view.getAlpha();
            if (alpha <= 0.0f) {
                return false;
            }
            if (alpha < 1.0f && view != v4bVar) {
                canvas.save();
                canvas.clipRect(view.getX(), (p00Var.u - a52Var.s) + cn.M(20.0f), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild3;
            }
            return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a52 a52Var = this.e0;
        if (!a52Var.K1.v(motionEvent)) {
            if (motionEvent.getAction() == 0 && a52Var.i3.b[0] != 0) {
                if (a52Var.n(getX() + motionEvent.getX(), getY() + motionEvent.getY())) {
                    if (a52Var.K1.A()) {
                        a52Var.dismiss();
                    }
                }
            }
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j42.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j42.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a52 a52Var = this.e0;
        io0 io0Var = a52Var.M1;
        if (io0Var != null) {
            n00 n00Var = a52Var.W;
            io0Var.u(cn.M(29.0f), cn.M(29.0f), n00Var.i, n00Var.h, true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a52 a52Var = this.e0;
        if (!a52Var.K1.v(motionEvent)) {
            if (!a52Var.Q && super.onTouchEvent(motionEvent)) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final void requestLayout() {
        if (this.b0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setTranslationY(float f) {
        a52 a52Var = this.e0;
        u32 u32Var = a52Var.E2;
        p00 p00Var = a52Var.i3;
        byte b = a52Var.H;
        if (b == 0) {
            this.c0 = f;
        }
        if (b == 1) {
            p00Var.t = Math.max(0.0f, -f);
        } else if (a52Var.X3 == null) {
            p00Var.t = 0.0f;
        }
        if (a52Var.H == 1) {
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            o42 o42Var = a52Var.K1;
            if (i < 0) {
                o42Var.setTranslationY(f);
                u32Var.setTranslationY(0.0f);
                f = 0.0f;
            } else {
                o42Var.setTranslationY(0.0f);
                u32Var.setTranslationY(((f / this.c0) * u32Var.getMeasuredHeight()) + (-f));
            }
            a52Var.d.invalidate();
        }
        super.setTranslationY(f + a52Var.H1);
        if (a52Var.H != 1) {
            a52Var.K1.u();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
    }
}
