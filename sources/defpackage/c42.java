package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
public final class c42 extends b6b {
    public int a0;
    public boolean b0;
    public float c0;
    public final Paint d0;
    public final t42 e0;

    public c42(t42 t42Var, Context context) {
        super(context, null);
        this.e0 = t42Var;
        this.d0 = new Paint();
    }

    @Override
    public final int J() {
        l00 l00Var = this.e0.W;
        int i = l00Var.g - l00Var.e;
        int i2 = 0;
        int max = Math.max(0, i);
        if (max >= an.M(20.0f)) {
            i2 = max;
        }
        this.f = i2;
        return i2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        t42 t42Var;
        krd krdVar;
        float f;
        b14 b14Var;
        j94 j94Var;
        krd krdVar2;
        int max;
        j94 j94Var2;
        int measuredHeight;
        RectF rectF;
        int i;
        RectF rectF2;
        int i2;
        int i3;
        int i4;
        int i5;
        t42 t42Var2 = this.e0;
        int i6 = t42Var2.w;
        eo0 eo0Var = t42Var2.M1;
        krd krdVar3 = t42Var2.a;
        if (t42Var2.K1 != null) {
            n00 n00Var = t42Var2.i3;
            if (n00Var.x) {
                float M = an.M(1.0f) + n00Var.u;
                t42Var2.e(n00Var.h, -n00Var.c, n00Var.i, M, canvas);
                if (n00Var.v > 0.0f) {
                    int M2 = an.M(24.0f);
                    float f2 = M2;
                    t42Var2.e(n00Var.h, M, i4 + M2, n00Var.u + f2, canvas);
                    t42Var2.e(i5 - M2, M, n00Var.i, n00Var.u + f2, canvas);
                }
                canvas2 = canvas;
            } else {
                t42Var2.e(n00Var.h, -n00Var.c, n00Var.i, an.M(45.0f) + n00Var.e, canvas);
                canvas2 = canvas;
            }
            t42Var = t42Var2;
            float f3 = 1.0f - t42Var.j4;
            a00 a00Var = t42Var.e4;
            n00 n00Var2 = t42Var.i3;
            int measuredWidth = getMeasuredWidth();
            int u0 = ord.u0(ord.rj, krdVar3);
            if (t42Var.t4) {
                rectF = t42Var.r4;
            } else {
                rectF = null;
            }
            RectF rectF3 = a00Var.e;
            int i7 = a00Var.b;
            f = 0.0f;
            Paint paint = a00Var.d;
            int round = Math.round(n00Var2.u);
            if (rectF == null) {
                a00Var.b(canvas2, n00Var2, measuredWidth, round);
                i2 = u0;
                i3 = round;
                i = i7;
                krdVar = krdVar3;
                rectF2 = rectF3;
            } else {
                float f4 = round - i7;
                float f5 = measuredWidth;
                i = i7;
                RectF rectF4 = rectF;
                krdVar = krdVar3;
                rectF2 = rectF3;
                i2 = u0;
                i3 = round;
                a00Var.c(canvas2, n00Var2, measuredWidth, i3, 0.0f, f4, f5, rectF.top);
                canvas2 = canvas;
                a00Var.c(canvas2, n00Var2, measuredWidth, i3, 0.0f, rectF4.bottom, f5, de9.v(45.0f, n00Var2.e, i7));
                a00Var.c(canvas2, n00Var2, measuredWidth, i3, 0.0f, rectF4.top, rectF4.left, rectF4.bottom);
                a00Var.c(canvas2, n00Var2, measuredWidth, i3, rectF4.right, rectF4.top, f5, rectF4.bottom);
            }
            int alpha = (int) (Color.alpha(i2) * f3 * n00Var2.v);
            if (alpha > 0) {
                float M3 = an.M(20.0f) + (i3 - i);
                int M4 = an.M(36.0f);
                rectF2.set((measuredWidth - M4) / 2.0f, M3, (measuredWidth + M4) / 2.0f, an.M(4.0f) + M3);
                paint.setColor(i2);
                paint.setAlpha(alpha);
                canvas2.drawRoundRect(rectF2, an.M(2.0f), an.M(2.0f), paint);
            }
        } else {
            canvas2 = canvas;
            t42Var = t42Var2;
            krdVar = krdVar3;
            f = 0.0f;
        }
        super.dispatchDraw(canvas);
        if (eo0Var != null && t42Var.K.w > 0) {
            b14 j0 = t42Var.j0();
            if (j0 != null && j0.e) {
                j94Var2 = j0.getEmojiView();
            } else {
                j94Var2 = null;
            }
            if (j94Var2 != null && ((!j94Var2.isLaidOut() || j94Var2.getHeight() <= 0) && (measuredHeight = (int) (getMeasuredHeight() - t42Var.d0)) < getMeasuredHeight())) {
                canvas2.save();
                eo0Var.setBounds(i6, measuredHeight, getMeasuredWidth() - i6, getMeasuredHeight());
                canvas2.clipPath(eo0Var.m());
                eo0Var.draw(canvas2);
                canvas2.restore();
            }
        }
        int i8 = t42Var.W.e;
        if (eo0Var != null && i8 > 0 && an.T0(i8) > f) {
            int i9 = 0;
            while (i9 < 2) {
                if (i9 == 0) {
                    b14Var = t42Var.Q1;
                } else {
                    b14Var = t42Var.b2;
                }
                if (b14Var != null) {
                    j94Var = b14Var.getEmojiView();
                } else {
                    j94Var = null;
                }
                if (j94Var != null && j94Var.getVisibility() == 0 && (max = Math.max(getMeasuredHeight() - i8, (int) j94Var.getY())) < getMeasuredHeight()) {
                    krdVar2 = krdVar;
                    int q1 = ord.q1(an.T0(i8), ord.u0(ord.tf, krdVar2));
                    Paint paint2 = this.d0;
                    paint2.setColor(q1);
                    canvas2.save();
                    eo0Var.setBounds(i6, (int) j94Var.getY(), getMeasuredWidth() - i6, getMeasuredHeight());
                    canvas2.clipPath(eo0Var.m());
                    canvas.drawRect(i6, max, getMeasuredWidth() - i6, getMeasuredHeight(), paint2);
                    canvas.restore();
                } else {
                    krdVar2 = krdVar;
                }
                i9++;
                canvas2 = canvas;
                krdVar = krdVar2;
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        t42 t42Var = this.e0;
        int i = t42Var.w;
        n4b n4bVar = t42Var.k2;
        n00 n00Var = t42Var.i3;
        eo0 eo0Var = t42Var.M1;
        if (view instanceof h42) {
            if (view.getAlpha() > 0.0f) {
                if (n00Var.m) {
                    canvas.save();
                    t42Var.e4.a(canvas, n00Var);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
                return super.drawChild(canvas, view, j);
            }
            return false;
        } else if (view != t42Var.j2 && view != n4bVar) {
            if ((view instanceof j94) && eo0Var != null) {
                canvas.save();
                eo0Var.setBounds(i, (int) view.getY(), getMeasuredWidth() - i, getMeasuredHeight());
                canvas.clipPath(eo0Var.m());
                eo0Var.draw(canvas);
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
            if (alpha < 1.0f && view != n4bVar) {
                canvas.save();
                canvas.clipRect(view.getX(), (n00Var.u - t42Var.s) + an.M(20.0f), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild3;
            }
            return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        t42 t42Var = this.e0;
        if (!t42Var.K1.v(motionEvent)) {
            if (motionEvent.getAction() == 0 && t42Var.i3.b[0] != 0) {
                if (t42Var.n(getX() + motionEvent.getX(), getY() + motionEvent.getY())) {
                    if (t42Var.K1.z()) {
                        t42Var.dismiss();
                    }
                }
            }
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c42.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c42.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        t42 t42Var = this.e0;
        eo0 eo0Var = t42Var.M1;
        if (eo0Var != null) {
            l00 l00Var = t42Var.W;
            eo0Var.u(an.M(29.0f), an.M(29.0f), l00Var.i, l00Var.h, true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        t42 t42Var = this.e0;
        if (!t42Var.K1.v(motionEvent)) {
            if (!t42Var.Q && super.onTouchEvent(motionEvent)) {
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
        t42 t42Var = this.e0;
        n32 n32Var = t42Var.E2;
        n00 n00Var = t42Var.i3;
        byte b = t42Var.H;
        if (b == 0) {
            this.c0 = f;
        }
        if (b == 1) {
            n00Var.t = Math.max(0.0f, -f);
        } else if (t42Var.X3 == null) {
            n00Var.t = 0.0f;
        }
        if (t42Var.H == 1) {
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            h42 h42Var = t42Var.K1;
            if (i < 0) {
                h42Var.setTranslationY(f);
                n32Var.setTranslationY(0.0f);
                f = 0.0f;
            } else {
                h42Var.setTranslationY(0.0f);
                n32Var.setTranslationY(((f / this.c0) * n32Var.getMeasuredHeight()) + (-f));
            }
            t42Var.d.invalidate();
        }
        super.setTranslationY(f + t42Var.H1);
        if (t42Var.H != 1) {
            t42Var.K1.u();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
    }
}
