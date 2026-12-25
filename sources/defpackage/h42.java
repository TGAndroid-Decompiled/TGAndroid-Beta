package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
public final class h42 extends j5b {
    public int a0;
    public boolean b0;
    public float c0;
    public final Paint d0;
    public final y42 e0;

    public h42(y42 y42Var, Context context) {
        super(context, null);
        this.e0 = y42Var;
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
        y42 y42Var;
        z6c z6cVar;
        float f;
        e14 e14Var;
        n94 n94Var;
        z6c z6cVar2;
        int max;
        n94 n94Var2;
        int measuredHeight;
        RectF rectF;
        int i;
        RectF rectF2;
        int i2;
        int i3;
        int i4;
        int i5;
        y42 y42Var2 = this.e0;
        int i6 = y42Var2.w;
        ho0 ho0Var = y42Var2.M1;
        z6c z6cVar3 = y42Var2.a;
        if (y42Var2.K1 != null) {
            p00 p00Var = y42Var2.i3;
            if (p00Var.x) {
                float M = cn.M(1.0f) + p00Var.u;
                y42Var2.e(p00Var.h, -p00Var.c, p00Var.i, M, canvas);
                if (p00Var.v > 0.0f) {
                    int M2 = cn.M(24.0f);
                    float f2 = M2;
                    y42Var2.e(p00Var.h, M, i4 + M2, p00Var.u + f2, canvas);
                    y42Var2.e(i5 - M2, M, p00Var.i, p00Var.u + f2, canvas);
                }
                canvas2 = canvas;
            } else {
                y42Var2.e(p00Var.h, -p00Var.c, p00Var.i, cn.M(45.0f) + p00Var.e, canvas);
                canvas2 = canvas;
            }
            y42Var = y42Var2;
            float f3 = 1.0f - y42Var.j4;
            c00 c00Var = y42Var.e4;
            p00 p00Var2 = y42Var.i3;
            int measuredWidth = getMeasuredWidth();
            int u0 = d7c.u0(d7c.rj, z6cVar3);
            if (y42Var.t4) {
                rectF = y42Var.r4;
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
                z6cVar = z6cVar3;
                rectF2 = rectF3;
            } else {
                float f4 = round - i7;
                float f5 = measuredWidth;
                i = i7;
                RectF rectF4 = rectF;
                z6cVar = z6cVar3;
                rectF2 = rectF3;
                i2 = u0;
                i3 = round;
                c00Var.c(canvas2, p00Var2, measuredWidth, i3, 0.0f, f4, f5, rectF.top);
                canvas2 = canvas;
                c00Var.c(canvas2, p00Var2, measuredWidth, i3, 0.0f, rectF4.bottom, f5, hd9.v(45.0f, p00Var2.e, i7));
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
            y42Var = y42Var2;
            z6cVar = z6cVar3;
            f = 0.0f;
        }
        super.dispatchDraw(canvas);
        if (ho0Var != null && y42Var.K.w > 0) {
            e14 i0 = y42Var.i0();
            if (i0 != null && i0.e) {
                n94Var2 = i0.getEmojiView();
            } else {
                n94Var2 = null;
            }
            if (n94Var2 != null && ((!n94Var2.isLaidOut() || n94Var2.getHeight() <= 0) && (measuredHeight = (int) (getMeasuredHeight() - y42Var.d0)) < getMeasuredHeight())) {
                canvas2.save();
                ho0Var.setBounds(i6, measuredHeight, getMeasuredWidth() - i6, getMeasuredHeight());
                canvas2.clipPath(ho0Var.m());
                ho0Var.draw(canvas2);
                canvas2.restore();
            }
        }
        int i8 = y42Var.W.e;
        if (ho0Var != null && i8 > 0 && cn.T0(i8) > f) {
            int i9 = 0;
            while (i9 < 2) {
                if (i9 == 0) {
                    e14Var = y42Var.Q1;
                } else {
                    e14Var = y42Var.b2;
                }
                if (e14Var != null) {
                    n94Var = e14Var.getEmojiView();
                } else {
                    n94Var = null;
                }
                if (n94Var != null && n94Var.getVisibility() == 0 && (max = Math.max(getMeasuredHeight() - i8, (int) n94Var.getY())) < getMeasuredHeight()) {
                    z6cVar2 = z6cVar;
                    int q1 = d7c.q1(cn.T0(i8), d7c.u0(d7c.tf, z6cVar2));
                    Paint paint2 = this.d0;
                    paint2.setColor(q1);
                    canvas2.save();
                    ho0Var.setBounds(i6, (int) n94Var.getY(), getMeasuredWidth() - i6, getMeasuredHeight());
                    canvas2.clipPath(ho0Var.m());
                    canvas.drawRect(i6, max, getMeasuredWidth() - i6, getMeasuredHeight(), paint2);
                    canvas.restore();
                } else {
                    z6cVar2 = z6cVar;
                }
                i9++;
                canvas2 = canvas;
                z6cVar = z6cVar2;
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        y42 y42Var = this.e0;
        int i = y42Var.w;
        v3b v3bVar = y42Var.k2;
        p00 p00Var = y42Var.i3;
        ho0 ho0Var = y42Var.M1;
        if (view instanceof m42) {
            if (view.getAlpha() > 0.0f) {
                if (p00Var.m) {
                    canvas.save();
                    y42Var.e4.a(canvas, p00Var);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
                return super.drawChild(canvas, view, j);
            }
            return false;
        } else if (view != y42Var.j2 && view != v3bVar) {
            if ((view instanceof n94) && ho0Var != null) {
                canvas.save();
                ho0Var.setBounds(i, (int) view.getY(), getMeasuredWidth() - i, getMeasuredHeight());
                canvas.clipPath(ho0Var.m());
                ho0Var.draw(canvas);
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
            if (alpha < 1.0f && view != v3bVar) {
                canvas.save();
                canvas.clipRect(view.getX(), (p00Var.u - y42Var.s) + cn.M(20.0f), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild3;
            }
            return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        y42 y42Var = this.e0;
        if (!y42Var.K1.v(motionEvent)) {
            if (motionEvent.getAction() == 0 && y42Var.i3.b[0] != 0) {
                if (y42Var.n(getX() + motionEvent.getX(), getY() + motionEvent.getY())) {
                    if (y42Var.K1.A()) {
                        y42Var.dismiss();
                    }
                }
            }
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h42.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h42.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        y42 y42Var = this.e0;
        ho0 ho0Var = y42Var.M1;
        if (ho0Var != null) {
            n00 n00Var = y42Var.W;
            ho0Var.u(cn.M(29.0f), cn.M(29.0f), n00Var.i, n00Var.h, true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        y42 y42Var = this.e0;
        if (!y42Var.K1.v(motionEvent)) {
            if (!y42Var.Q && super.onTouchEvent(motionEvent)) {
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
        y42 y42Var = this.e0;
        s32 s32Var = y42Var.E2;
        p00 p00Var = y42Var.i3;
        byte b = y42Var.H;
        if (b == 0) {
            this.c0 = f;
        }
        if (b == 1) {
            p00Var.t = Math.max(0.0f, -f);
        } else if (y42Var.X3 == null) {
            p00Var.t = 0.0f;
        }
        if (y42Var.H == 1) {
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            m42 m42Var = y42Var.K1;
            if (i < 0) {
                m42Var.setTranslationY(f);
                s32Var.setTranslationY(0.0f);
                f = 0.0f;
            } else {
                m42Var.setTranslationY(0.0f);
                s32Var.setTranslationY(((f / this.c0) * s32Var.getMeasuredHeight()) + (-f));
            }
            y42Var.d.invalidate();
        }
        super.setTranslationY(f + y42Var.H1);
        if (y42Var.H != 1) {
            y42Var.K1.u();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
    }
}
