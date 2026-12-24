package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
public final class d22 extends oya {
    public int U;
    public boolean V;
    public float W;
    public final Paint a0;
    public final u22 b0;

    public d22(u22 u22Var, Context context) {
        super(context, null);
        this.b0 = u22Var;
        this.a0 = new Paint();
    }

    @Override
    public final int J() {
        gz gzVar = this.b0.T;
        int i = gzVar.g - gzVar.e;
        int i2 = 0;
        int max = Math.max(0, i);
        if (max >= bm.M(20.0f)) {
            i2 = max;
        }
        this.f = i2;
        return i2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        u22 u22Var;
        k0c k0cVar;
        float f;
        nx3 nx3Var;
        n54 n54Var;
        k0c k0cVar2;
        int max;
        n54 n54Var2;
        int measuredHeight;
        RectF rectF;
        int i;
        RectF rectF2;
        int i2;
        int i3;
        int i4;
        int i5;
        u22 u22Var2 = this.b0;
        int i6 = u22Var2.w;
        qm0 qm0Var = u22Var2.J1;
        k0c k0cVar3 = u22Var2.a;
        if (u22Var2.H1 != null) {
            iz izVar = u22Var2.f3;
            if (izVar.x) {
                float M = bm.M(1.0f) + izVar.u;
                u22Var2.e(izVar.h, -izVar.c, izVar.i, M, canvas);
                if (izVar.v > 0.0f) {
                    int M2 = bm.M(24.0f);
                    float f2 = M2;
                    u22Var2.e(izVar.h, M, i4 + M2, izVar.u + f2, canvas);
                    u22Var2.e(i5 - M2, M, izVar.i, izVar.u + f2, canvas);
                }
                canvas2 = canvas;
            } else {
                u22Var2.e(izVar.h, -izVar.c, izVar.i, bm.M(45.0f) + izVar.e, canvas);
                canvas2 = canvas;
            }
            u22Var = u22Var2;
            float f3 = 1.0f - u22Var.g4;
            wy wyVar = u22Var.b4;
            iz izVar2 = u22Var.f3;
            int measuredWidth = getMeasuredWidth();
            int u0 = p0c.u0(p0c.rj, k0cVar3);
            if (u22Var.q4) {
                rectF = u22Var.o4;
            } else {
                rectF = null;
            }
            RectF rectF3 = wyVar.e;
            int i7 = wyVar.b;
            f = 0.0f;
            Paint paint = wyVar.d;
            int round = Math.round(izVar2.u);
            if (rectF == null) {
                wyVar.b(canvas2, izVar2, measuredWidth, round);
                i2 = u0;
                i3 = round;
                i = i7;
                k0cVar = k0cVar3;
                rectF2 = rectF3;
            } else {
                float f4 = round - i7;
                float f5 = measuredWidth;
                i = i7;
                RectF rectF4 = rectF;
                k0cVar = k0cVar3;
                rectF2 = rectF3;
                i2 = u0;
                i3 = round;
                wyVar.c(canvas2, izVar2, measuredWidth, i3, 0.0f, f4, f5, rectF.top);
                canvas2 = canvas;
                wyVar.c(canvas2, izVar2, measuredWidth, i3, 0.0f, rectF4.bottom, f5, nu9.w(45.0f, izVar2.e, i7));
                wyVar.c(canvas2, izVar2, measuredWidth, i3, 0.0f, rectF4.top, rectF4.left, rectF4.bottom);
                wyVar.c(canvas2, izVar2, measuredWidth, i3, rectF4.right, rectF4.top, f5, rectF4.bottom);
            }
            int alpha = (int) (Color.alpha(i2) * f3 * izVar2.v);
            if (alpha > 0) {
                float M3 = bm.M(20.0f) + (i3 - i);
                int M4 = bm.M(36.0f);
                rectF2.set((measuredWidth - M4) / 2.0f, M3, (measuredWidth + M4) / 2.0f, bm.M(4.0f) + M3);
                paint.setColor(i2);
                paint.setAlpha(alpha);
                canvas2.drawRoundRect(rectF2, bm.M(2.0f), bm.M(2.0f), paint);
            }
        } else {
            canvas2 = canvas;
            u22Var = u22Var2;
            k0cVar = k0cVar3;
            f = 0.0f;
        }
        super.dispatchDraw(canvas);
        if (qm0Var != null && u22Var.H.w > 0) {
            nx3 i0 = u22Var.i0();
            if (i0 != null && i0.e) {
                n54Var2 = i0.getEmojiView();
            } else {
                n54Var2 = null;
            }
            if (n54Var2 != null && ((!n54Var2.isLaidOut() || n54Var2.getHeight() <= 0) && (measuredHeight = (int) (getMeasuredHeight() - u22Var.a0)) < getMeasuredHeight())) {
                canvas2.save();
                qm0Var.setBounds(i6, measuredHeight, getMeasuredWidth() - i6, getMeasuredHeight());
                canvas2.clipPath(qm0Var.m());
                qm0Var.draw(canvas2);
                canvas2.restore();
            }
        }
        int i8 = u22Var.T.e;
        if (qm0Var != null && i8 > 0 && bm.T0(i8) > f) {
            int i9 = 0;
            while (i9 < 2) {
                if (i9 == 0) {
                    nx3Var = u22Var.N1;
                } else {
                    nx3Var = u22Var.Y1;
                }
                if (nx3Var != null) {
                    n54Var = nx3Var.getEmojiView();
                } else {
                    n54Var = null;
                }
                if (n54Var != null && n54Var.getVisibility() == 0 && (max = Math.max(getMeasuredHeight() - i8, (int) n54Var.getY())) < getMeasuredHeight()) {
                    k0cVar2 = k0cVar;
                    int p1 = p0c.p1(bm.T0(i8), p0c.u0(p0c.tf, k0cVar2));
                    Paint paint2 = this.a0;
                    paint2.setColor(p1);
                    canvas2.save();
                    qm0Var.setBounds(i6, (int) n54Var.getY(), getMeasuredWidth() - i6, getMeasuredHeight());
                    canvas2.clipPath(qm0Var.m());
                    canvas.drawRect(i6, max, getMeasuredWidth() - i6, getMeasuredHeight(), paint2);
                    canvas.restore();
                } else {
                    k0cVar2 = k0cVar;
                }
                i9++;
                canvas2 = canvas;
                k0cVar = k0cVar2;
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        u22 u22Var = this.b0;
        int i = u22Var.w;
        dxa dxaVar = u22Var.h2;
        iz izVar = u22Var.f3;
        qm0 qm0Var = u22Var.J1;
        if (view instanceof i22) {
            if (view.getAlpha() > 0.0f) {
                if (izVar.m) {
                    canvas.save();
                    u22Var.b4.a(canvas, izVar);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
                return super.drawChild(canvas, view, j);
            }
            return false;
        } else if (view != u22Var.g2 && view != dxaVar) {
            if ((view instanceof n54) && qm0Var != null) {
                canvas.save();
                qm0Var.setBounds(i, (int) view.getY(), getMeasuredWidth() - i, getMeasuredHeight());
                canvas.clipPath(qm0Var.m());
                qm0Var.draw(canvas);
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
            if (alpha < 1.0f && view != dxaVar) {
                canvas.save();
                canvas.clipRect(view.getX(), (izVar.u - u22Var.s) + bm.M(20.0f), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild3;
            }
            return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        u22 u22Var = this.b0;
        if (!u22Var.H1.v(motionEvent)) {
            if (motionEvent.getAction() == 0 && u22Var.f3.b[0] != 0) {
                if (u22Var.n(getX() + motionEvent.getX(), getY() + motionEvent.getY())) {
                    if (u22Var.H1.A()) {
                        u22Var.dismiss();
                    }
                }
            }
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d22.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d22.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        u22 u22Var = this.b0;
        qm0 qm0Var = u22Var.J1;
        if (qm0Var != null) {
            gz gzVar = u22Var.T;
            qm0Var.u(bm.M(29.0f), bm.M(29.0f), gzVar.i, gzVar.h, true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        u22 u22Var = this.b0;
        if (!u22Var.H1.v(motionEvent)) {
            if (!u22Var.N && super.onTouchEvent(motionEvent)) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final void requestLayout() {
        if (this.V) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setTranslationY(float f) {
        u22 u22Var = this.b0;
        o12 o12Var = u22Var.B2;
        iz izVar = u22Var.f3;
        byte b = u22Var.E;
        if (b == 0) {
            this.W = f;
        }
        if (b == 1) {
            izVar.t = Math.max(0.0f, -f);
        } else if (u22Var.U3 == null) {
            izVar.t = 0.0f;
        }
        if (u22Var.E == 1) {
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            i22 i22Var = u22Var.H1;
            if (i < 0) {
                i22Var.setTranslationY(f);
                o12Var.setTranslationY(0.0f);
                f = 0.0f;
            } else {
                i22Var.setTranslationY(0.0f);
                o12Var.setTranslationY(((f / this.W) * o12Var.getMeasuredHeight()) + (-f));
            }
            u22Var.d.invalidate();
        }
        super.setTranslationY(f + u22Var.E1);
        if (u22Var.E != 1) {
            u22Var.H1.u();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
    }
}
