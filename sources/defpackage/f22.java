package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
public final class f22 extends psa {
    public int q0;
    public boolean r0;
    public float s0;
    public final Paint t0;
    public final w22 u0;

    public f22(w22 w22Var, Context context) {
        super(context, null);
        this.u0 = w22Var;
        this.t0 = new Paint();
    }

    @Override
    public final int R() {
        vy vyVar = this.u0.T;
        int i = vyVar.g - vyVar.e;
        int i2 = 0;
        int max = Math.max(0, i);
        if (max >= ol.M(20.0f)) {
            i2 = max;
        }
        this.f = i2;
        return i2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        w22 w22Var;
        stb stbVar;
        float f;
        nw3 nw3Var;
        r44 r44Var;
        stb stbVar2;
        int max;
        r44 r44Var2;
        int measuredHeight;
        RectF rectF;
        int i;
        RectF rectF2;
        int i2;
        int i3;
        int i4;
        int i5;
        w22 w22Var2 = this.u0;
        int i6 = w22Var2.w;
        gm0 gm0Var = w22Var2.J1;
        stb stbVar3 = w22Var2.a;
        if (w22Var2.H1 != null) {
            xy xyVar = w22Var2.f3;
            if (xyVar.x) {
                float M = ol.M(1.0f) + xyVar.u;
                w22Var2.e(xyVar.h, -xyVar.c, xyVar.i, M, canvas);
                if (xyVar.v > 0.0f) {
                    int M2 = ol.M(24.0f);
                    float f2 = M2;
                    w22Var2.e(xyVar.h, M, i4 + M2, xyVar.u + f2, canvas);
                    w22Var2.e(i5 - M2, M, xyVar.i, xyVar.u + f2, canvas);
                }
                canvas2 = canvas;
            } else {
                w22Var2.e(xyVar.h, -xyVar.c, xyVar.i, ol.M(45.0f) + xyVar.e, canvas);
                canvas2 = canvas;
            }
            w22Var = w22Var2;
            float f3 = 1.0f - w22Var.g4;
            ly lyVar = w22Var.b4;
            xy xyVar2 = w22Var.f3;
            int measuredWidth = getMeasuredWidth();
            int v0 = xtb.v0(xtb.zj, stbVar3);
            if (w22Var.q4) {
                rectF = w22Var.o4;
            } else {
                rectF = null;
            }
            RectF rectF3 = lyVar.e;
            int i7 = lyVar.b;
            f = 0.0f;
            Paint paint = lyVar.d;
            int round = Math.round(xyVar2.u);
            if (rectF == null) {
                lyVar.b(canvas2, xyVar2, measuredWidth, round);
                i2 = v0;
                i3 = round;
                i = i7;
                stbVar = stbVar3;
                rectF2 = rectF3;
            } else {
                float f4 = round - i7;
                float f5 = measuredWidth;
                i = i7;
                RectF rectF4 = rectF;
                stbVar = stbVar3;
                rectF2 = rectF3;
                i2 = v0;
                i3 = round;
                lyVar.c(canvas2, xyVar2, measuredWidth, i3, 0.0f, f4, f5, rectF.top);
                canvas2 = canvas;
                lyVar.c(canvas2, xyVar2, measuredWidth, i3, 0.0f, rectF4.bottom, f5, dn9.w(45.0f, xyVar2.e, i7));
                lyVar.c(canvas2, xyVar2, measuredWidth, i3, 0.0f, rectF4.top, rectF4.left, rectF4.bottom);
                lyVar.c(canvas2, xyVar2, measuredWidth, i3, rectF4.right, rectF4.top, f5, rectF4.bottom);
            }
            int alpha = (int) (Color.alpha(i2) * f3 * xyVar2.v);
            if (alpha > 0) {
                float M3 = ol.M(20.0f) + (i3 - i);
                int M4 = ol.M(36.0f);
                rectF2.set((measuredWidth - M4) / 2.0f, M3, (measuredWidth + M4) / 2.0f, ol.M(4.0f) + M3);
                paint.setColor(i2);
                paint.setAlpha(alpha);
                canvas2.drawRoundRect(rectF2, ol.M(2.0f), ol.M(2.0f), paint);
            }
        } else {
            canvas2 = canvas;
            w22Var = w22Var2;
            stbVar = stbVar3;
            f = 0.0f;
        }
        super.dispatchDraw(canvas);
        if (gm0Var != null && w22Var.H.w > 0) {
            nw3 j0 = w22Var.j0();
            if (j0 != null && j0.e) {
                r44Var2 = j0.getEmojiView();
            } else {
                r44Var2 = null;
            }
            if (r44Var2 != null && ((!r44Var2.isLaidOut() || r44Var2.getHeight() <= 0) && (measuredHeight = (int) (getMeasuredHeight() - w22Var.a0)) < getMeasuredHeight())) {
                canvas2.save();
                gm0Var.setBounds(i6, measuredHeight, getMeasuredWidth() - i6, getMeasuredHeight());
                canvas2.clipPath(gm0Var.m());
                gm0Var.draw(canvas2);
                canvas2.restore();
            }
        }
        int i8 = w22Var.T.e;
        if (gm0Var != null && i8 > 0 && ol.R0(i8) > f) {
            int i9 = 0;
            while (i9 < 2) {
                if (i9 == 0) {
                    nw3Var = w22Var.N1;
                } else {
                    nw3Var = w22Var.Y1;
                }
                if (nw3Var != null) {
                    r44Var = nw3Var.getEmojiView();
                } else {
                    r44Var = null;
                }
                if (r44Var != null && r44Var.getVisibility() == 0 && (max = Math.max(getMeasuredHeight() - i8, (int) r44Var.getY())) < getMeasuredHeight()) {
                    stbVar2 = stbVar;
                    int p1 = xtb.p1(ol.R0(i8), xtb.v0(xtb.zf, stbVar2));
                    Paint paint2 = this.t0;
                    paint2.setColor(p1);
                    canvas2.save();
                    gm0Var.setBounds(i6, (int) r44Var.getY(), getMeasuredWidth() - i6, getMeasuredHeight());
                    canvas2.clipPath(gm0Var.m());
                    canvas.drawRect(i6, max, getMeasuredWidth() - i6, getMeasuredHeight(), paint2);
                    canvas.restore();
                } else {
                    stbVar2 = stbVar;
                }
                i9++;
                canvas2 = canvas;
                stbVar = stbVar2;
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        w22 w22Var = this.u0;
        int i = w22Var.w;
        bra braVar = w22Var.h2;
        xy xyVar = w22Var.f3;
        gm0 gm0Var = w22Var.J1;
        if (view instanceof k22) {
            if (view.getAlpha() > 0.0f) {
                if (xyVar.m) {
                    canvas.save();
                    w22Var.b4.a(canvas, xyVar);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
                return super.drawChild(canvas, view, j);
            }
            return false;
        } else if (view != w22Var.g2 && view != braVar) {
            if ((view instanceof r44) && gm0Var != null) {
                canvas.save();
                gm0Var.setBounds(i, (int) view.getY(), getMeasuredWidth() - i, getMeasuredHeight());
                canvas.clipPath(gm0Var.m());
                gm0Var.draw(canvas);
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
            if (alpha < 1.0f && view != braVar) {
                canvas.save();
                canvas.clipRect(view.getX(), (xyVar.u - w22Var.s) + ol.M(20.0f), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild3;
            }
            return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        w22 w22Var = this.u0;
        if (!w22Var.H1.u(motionEvent)) {
            if (motionEvent.getAction() == 0 && w22Var.f3.b[0] != 0) {
                if (w22Var.n(getX() + motionEvent.getX(), getY() + motionEvent.getY())) {
                    if (w22Var.H1.y()) {
                        w22Var.dismiss();
                    }
                }
            }
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f22.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f22.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        w22 w22Var = this.u0;
        gm0 gm0Var = w22Var.J1;
        if (gm0Var != null) {
            vy vyVar = w22Var.T;
            gm0Var.u(ol.M(29.0f), ol.M(29.0f), vyVar.i, vyVar.h, true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        w22 w22Var = this.u0;
        if (!w22Var.H1.u(motionEvent)) {
            if (!w22Var.N && super.onTouchEvent(motionEvent)) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final void requestLayout() {
        if (this.r0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setTranslationY(float f) {
        w22 w22Var = this.u0;
        q12 q12Var = w22Var.B2;
        xy xyVar = w22Var.f3;
        byte b = w22Var.E;
        if (b == 0) {
            this.s0 = f;
        }
        if (b == 1) {
            xyVar.t = Math.max(0.0f, -f);
        } else if (w22Var.U3 == null) {
            xyVar.t = 0.0f;
        }
        if (w22Var.E == 1) {
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            k22 k22Var = w22Var.H1;
            if (i < 0) {
                k22Var.setTranslationY(f);
                q12Var.setTranslationY(0.0f);
                f = 0.0f;
            } else {
                k22Var.setTranslationY(0.0f);
                q12Var.setTranslationY(((f / this.s0) * q12Var.getMeasuredHeight()) + (-f));
            }
            w22Var.d.invalidate();
        }
        super.setTranslationY(f + w22Var.E1);
        if (w22Var.E != 1) {
            w22Var.H1.t();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
    }

    @Override
    public final void I(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
    }
}
