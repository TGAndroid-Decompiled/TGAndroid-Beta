package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
public final class g22 extends psa {
    public int q0;
    public boolean r0;
    public float s0;
    public final Paint t0;
    public final x22 u0;

    public g22(x22 x22Var, Context context) {
        super(context, null);
        this.u0 = x22Var;
        this.t0 = new Paint();
    }

    @Override
    public final int R() {
        wy wyVar = this.u0.T;
        int i = wyVar.g - wyVar.e;
        int i2 = 0;
        int max = Math.max(0, i);
        if (max >= pl.M(20.0f)) {
            i2 = max;
        }
        this.f = i2;
        return i2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        x22 x22Var;
        stb stbVar;
        float f;
        ow3 ow3Var;
        s44 s44Var;
        stb stbVar2;
        int max;
        s44 s44Var2;
        int measuredHeight;
        RectF rectF;
        int i;
        RectF rectF2;
        int i2;
        int i3;
        int i4;
        int i5;
        x22 x22Var2 = this.u0;
        int i6 = x22Var2.w;
        hm0 hm0Var = x22Var2.J1;
        stb stbVar3 = x22Var2.a;
        if (x22Var2.H1 != null) {
            yy yyVar = x22Var2.f3;
            if (yyVar.x) {
                float M = pl.M(1.0f) + yyVar.u;
                x22Var2.e(yyVar.h, -yyVar.c, yyVar.i, M, canvas);
                if (yyVar.v > 0.0f) {
                    int M2 = pl.M(24.0f);
                    float f2 = M2;
                    x22Var2.e(yyVar.h, M, i4 + M2, yyVar.u + f2, canvas);
                    x22Var2.e(i5 - M2, M, yyVar.i, yyVar.u + f2, canvas);
                }
                canvas2 = canvas;
            } else {
                x22Var2.e(yyVar.h, -yyVar.c, yyVar.i, pl.M(45.0f) + yyVar.e, canvas);
                canvas2 = canvas;
            }
            x22Var = x22Var2;
            float f3 = 1.0f - x22Var.g4;
            my myVar = x22Var.b4;
            yy yyVar2 = x22Var.f3;
            int measuredWidth = getMeasuredWidth();
            int v0 = wtb.v0(wtb.zj, stbVar3);
            if (x22Var.q4) {
                rectF = x22Var.o4;
            } else {
                rectF = null;
            }
            RectF rectF3 = myVar.e;
            int i7 = myVar.b;
            f = 0.0f;
            Paint paint = myVar.d;
            int round = Math.round(yyVar2.u);
            if (rectF == null) {
                myVar.b(canvas2, yyVar2, measuredWidth, round);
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
                myVar.c(canvas2, yyVar2, measuredWidth, i3, 0.0f, f4, f5, rectF.top);
                canvas2 = canvas;
                myVar.c(canvas2, yyVar2, measuredWidth, i3, 0.0f, rectF4.bottom, f5, ep9.v(45.0f, yyVar2.e, i7));
                myVar.c(canvas2, yyVar2, measuredWidth, i3, 0.0f, rectF4.top, rectF4.left, rectF4.bottom);
                myVar.c(canvas2, yyVar2, measuredWidth, i3, rectF4.right, rectF4.top, f5, rectF4.bottom);
            }
            int alpha = (int) (Color.alpha(i2) * f3 * yyVar2.v);
            if (alpha > 0) {
                float M3 = pl.M(20.0f) + (i3 - i);
                int M4 = pl.M(36.0f);
                rectF2.set((measuredWidth - M4) / 2.0f, M3, (measuredWidth + M4) / 2.0f, pl.M(4.0f) + M3);
                paint.setColor(i2);
                paint.setAlpha(alpha);
                canvas2.drawRoundRect(rectF2, pl.M(2.0f), pl.M(2.0f), paint);
            }
        } else {
            canvas2 = canvas;
            x22Var = x22Var2;
            stbVar = stbVar3;
            f = 0.0f;
        }
        super.dispatchDraw(canvas);
        if (hm0Var != null && x22Var.H.w > 0) {
            ow3 j0 = x22Var.j0();
            if (j0 != null && j0.e) {
                s44Var2 = j0.getEmojiView();
            } else {
                s44Var2 = null;
            }
            if (s44Var2 != null && ((!s44Var2.isLaidOut() || s44Var2.getHeight() <= 0) && (measuredHeight = (int) (getMeasuredHeight() - x22Var.a0)) < getMeasuredHeight())) {
                canvas2.save();
                hm0Var.setBounds(i6, measuredHeight, getMeasuredWidth() - i6, getMeasuredHeight());
                canvas2.clipPath(hm0Var.m());
                hm0Var.draw(canvas2);
                canvas2.restore();
            }
        }
        int i8 = x22Var.T.e;
        if (hm0Var != null && i8 > 0 && pl.R0(i8) > f) {
            int i9 = 0;
            while (i9 < 2) {
                if (i9 == 0) {
                    ow3Var = x22Var.N1;
                } else {
                    ow3Var = x22Var.Y1;
                }
                if (ow3Var != null) {
                    s44Var = ow3Var.getEmojiView();
                } else {
                    s44Var = null;
                }
                if (s44Var != null && s44Var.getVisibility() == 0 && (max = Math.max(getMeasuredHeight() - i8, (int) s44Var.getY())) < getMeasuredHeight()) {
                    stbVar2 = stbVar;
                    int p1 = wtb.p1(pl.R0(i8), wtb.v0(wtb.zf, stbVar2));
                    Paint paint2 = this.t0;
                    paint2.setColor(p1);
                    canvas2.save();
                    hm0Var.setBounds(i6, (int) s44Var.getY(), getMeasuredWidth() - i6, getMeasuredHeight());
                    canvas2.clipPath(hm0Var.m());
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
        x22 x22Var = this.u0;
        int i = x22Var.w;
        bra braVar = x22Var.h2;
        yy yyVar = x22Var.f3;
        hm0 hm0Var = x22Var.J1;
        if (view instanceof l22) {
            if (view.getAlpha() > 0.0f) {
                if (yyVar.m) {
                    canvas.save();
                    x22Var.b4.a(canvas, yyVar);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
                return super.drawChild(canvas, view, j);
            }
            return false;
        } else if (view != x22Var.g2 && view != braVar) {
            if ((view instanceof s44) && hm0Var != null) {
                canvas.save();
                hm0Var.setBounds(i, (int) view.getY(), getMeasuredWidth() - i, getMeasuredHeight());
                canvas.clipPath(hm0Var.m());
                hm0Var.draw(canvas);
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
                canvas.clipRect(view.getX(), (yyVar.u - x22Var.s) + pl.M(20.0f), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild3;
            }
            return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        x22 x22Var = this.u0;
        if (!x22Var.H1.u(motionEvent)) {
            if (motionEvent.getAction() == 0 && x22Var.f3.b[0] != 0) {
                if (x22Var.n(getX() + motionEvent.getX(), getY() + motionEvent.getY())) {
                    if (x22Var.H1.y()) {
                        x22Var.dismiss();
                    }
                }
            }
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g22.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g22.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        x22 x22Var = this.u0;
        hm0 hm0Var = x22Var.J1;
        if (hm0Var != null) {
            wy wyVar = x22Var.T;
            hm0Var.u(pl.M(29.0f), pl.M(29.0f), wyVar.i, wyVar.h, true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        x22 x22Var = this.u0;
        if (!x22Var.H1.u(motionEvent)) {
            if (!x22Var.N && super.onTouchEvent(motionEvent)) {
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
        x22 x22Var = this.u0;
        r12 r12Var = x22Var.B2;
        yy yyVar = x22Var.f3;
        byte b = x22Var.E;
        if (b == 0) {
            this.s0 = f;
        }
        if (b == 1) {
            yyVar.t = Math.max(0.0f, -f);
        } else if (x22Var.U3 == null) {
            yyVar.t = 0.0f;
        }
        if (x22Var.E == 1) {
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            l22 l22Var = x22Var.H1;
            if (i < 0) {
                l22Var.setTranslationY(f);
                r12Var.setTranslationY(0.0f);
                f = 0.0f;
            } else {
                l22Var.setTranslationY(0.0f);
                r12Var.setTranslationY(((f / this.s0) * r12Var.getMeasuredHeight()) + (-f));
            }
            x22Var.d.invalidate();
        }
        super.setTranslationY(f + x22Var.E1);
        if (x22Var.E != 1) {
            x22Var.H1.t();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
    }

    @Override
    public final void I(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
    }
}
