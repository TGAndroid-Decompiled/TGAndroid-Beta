package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
public final class k22 extends jwa {
    public int U;
    public boolean V;
    public float W;
    public final Paint a0;
    public final b32 b0;

    public k22(b32 b32Var, Context context) {
        super(context, null);
        this.b0 = b32Var;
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
        b32 b32Var;
        rxb rxbVar;
        float f;
        jx3 jx3Var;
        m54 m54Var;
        rxb rxbVar2;
        int max;
        m54 m54Var2;
        int measuredHeight;
        RectF rectF;
        int i;
        RectF rectF2;
        int i2;
        int i3;
        int i4;
        int i5;
        b32 b32Var2 = this.b0;
        int i6 = b32Var2.w;
        rm0 rm0Var = b32Var2.J1;
        rxb rxbVar3 = b32Var2.a;
        if (b32Var2.H1 != null) {
            iz izVar = b32Var2.f3;
            if (izVar.x) {
                float M = bm.M(1.0f) + izVar.u;
                b32Var2.e(izVar.h, -izVar.c, izVar.i, M, canvas);
                if (izVar.v > 0.0f) {
                    int M2 = bm.M(24.0f);
                    float f2 = M2;
                    b32Var2.e(izVar.h, M, i4 + M2, izVar.u + f2, canvas);
                    b32Var2.e(i5 - M2, M, izVar.i, izVar.u + f2, canvas);
                }
                canvas2 = canvas;
            } else {
                b32Var2.e(izVar.h, -izVar.c, izVar.i, bm.M(45.0f) + izVar.e, canvas);
                canvas2 = canvas;
            }
            b32Var = b32Var2;
            float f3 = 1.0f - b32Var.g4;
            wy wyVar = b32Var.b4;
            iz izVar2 = b32Var.f3;
            int measuredWidth = getMeasuredWidth();
            int u0 = vxb.u0(vxb.rj, rxbVar3);
            if (b32Var.q4) {
                rectF = b32Var.o4;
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
                rxbVar = rxbVar3;
                rectF2 = rectF3;
            } else {
                float f4 = round - i7;
                float f5 = measuredWidth;
                i = i7;
                RectF rectF4 = rectF;
                rxbVar = rxbVar3;
                rectF2 = rectF3;
                i2 = u0;
                i3 = round;
                wyVar.c(canvas2, izVar2, measuredWidth, i3, 0.0f, f4, f5, rectF.top);
                canvas2 = canvas;
                wyVar.c(canvas2, izVar2, measuredWidth, i3, 0.0f, rectF4.bottom, f5, ms9.v(45.0f, izVar2.e, i7));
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
            b32Var = b32Var2;
            rxbVar = rxbVar3;
            f = 0.0f;
        }
        super.dispatchDraw(canvas);
        if (rm0Var != null && b32Var.H.w > 0) {
            jx3 j0 = b32Var.j0();
            if (j0 != null && j0.e) {
                m54Var2 = j0.getEmojiView();
            } else {
                m54Var2 = null;
            }
            if (m54Var2 != null && ((!m54Var2.isLaidOut() || m54Var2.getHeight() <= 0) && (measuredHeight = (int) (getMeasuredHeight() - b32Var.a0)) < getMeasuredHeight())) {
                canvas2.save();
                rm0Var.setBounds(i6, measuredHeight, getMeasuredWidth() - i6, getMeasuredHeight());
                canvas2.clipPath(rm0Var.m());
                rm0Var.draw(canvas2);
                canvas2.restore();
            }
        }
        int i8 = b32Var.T.e;
        if (rm0Var != null && i8 > 0 && bm.S0(i8) > f) {
            int i9 = 0;
            while (i9 < 2) {
                if (i9 == 0) {
                    jx3Var = b32Var.N1;
                } else {
                    jx3Var = b32Var.Y1;
                }
                if (jx3Var != null) {
                    m54Var = jx3Var.getEmojiView();
                } else {
                    m54Var = null;
                }
                if (m54Var != null && m54Var.getVisibility() == 0 && (max = Math.max(getMeasuredHeight() - i8, (int) m54Var.getY())) < getMeasuredHeight()) {
                    rxbVar2 = rxbVar;
                    int p1 = vxb.p1(bm.S0(i8), vxb.u0(vxb.tf, rxbVar2));
                    Paint paint2 = this.a0;
                    paint2.setColor(p1);
                    canvas2.save();
                    rm0Var.setBounds(i6, (int) m54Var.getY(), getMeasuredWidth() - i6, getMeasuredHeight());
                    canvas2.clipPath(rm0Var.m());
                    canvas.drawRect(i6, max, getMeasuredWidth() - i6, getMeasuredHeight(), paint2);
                    canvas.restore();
                } else {
                    rxbVar2 = rxbVar;
                }
                i9++;
                canvas2 = canvas;
                rxbVar = rxbVar2;
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        b32 b32Var = this.b0;
        int i = b32Var.w;
        yua yuaVar = b32Var.h2;
        iz izVar = b32Var.f3;
        rm0 rm0Var = b32Var.J1;
        if (view instanceof p22) {
            if (view.getAlpha() > 0.0f) {
                if (izVar.m) {
                    canvas.save();
                    b32Var.b4.a(canvas, izVar);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
                return super.drawChild(canvas, view, j);
            }
            return false;
        } else if (view != b32Var.g2 && view != yuaVar) {
            if ((view instanceof m54) && rm0Var != null) {
                canvas.save();
                rm0Var.setBounds(i, (int) view.getY(), getMeasuredWidth() - i, getMeasuredHeight());
                canvas.clipPath(rm0Var.m());
                rm0Var.draw(canvas);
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
            if (alpha < 1.0f && view != yuaVar) {
                canvas.save();
                canvas.clipRect(view.getX(), (izVar.u - b32Var.s) + bm.M(20.0f), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild3;
            }
            return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        b32 b32Var = this.b0;
        if (!b32Var.H1.v(motionEvent)) {
            if (motionEvent.getAction() == 0 && b32Var.f3.b[0] != 0) {
                if (b32Var.n(getX() + motionEvent.getX(), getY() + motionEvent.getY())) {
                    if (b32Var.H1.A()) {
                        b32Var.dismiss();
                    }
                }
            }
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k22.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k22.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        b32 b32Var = this.b0;
        rm0 rm0Var = b32Var.J1;
        if (rm0Var != null) {
            gz gzVar = b32Var.T;
            rm0Var.u(bm.M(29.0f), bm.M(29.0f), gzVar.i, gzVar.h, true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        b32 b32Var = this.b0;
        if (!b32Var.H1.v(motionEvent)) {
            if (!b32Var.N && super.onTouchEvent(motionEvent)) {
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
        b32 b32Var = this.b0;
        v12 v12Var = b32Var.B2;
        iz izVar = b32Var.f3;
        byte b = b32Var.E;
        if (b == 0) {
            this.W = f;
        }
        if (b == 1) {
            izVar.t = Math.max(0.0f, -f);
        } else if (b32Var.U3 == null) {
            izVar.t = 0.0f;
        }
        if (b32Var.E == 1) {
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            p22 p22Var = b32Var.H1;
            if (i < 0) {
                p22Var.setTranslationY(f);
                v12Var.setTranslationY(0.0f);
                f = 0.0f;
            } else {
                p22Var.setTranslationY(0.0f);
                v12Var.setTranslationY(((f / this.W) * v12Var.getMeasuredHeight()) + (-f));
            }
            b32Var.d.invalidate();
        }
        super.setTranslationY(f + b32Var.E1);
        if (b32Var.E != 1) {
            b32Var.H1.u();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
    }
}
