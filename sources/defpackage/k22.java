package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
public final class k22 extends kua {
    public int T;
    public boolean U;
    public float V;
    public final Paint W;
    public final b32 a0;

    public k22(b32 b32Var, Context context) {
        super(context, null);
        this.a0 = b32Var;
        this.W = new Paint();
    }

    @Override
    public final int J() {
        bz bzVar = this.a0.T;
        int i = bzVar.g - bzVar.e;
        int i2 = 0;
        int max = Math.max(0, i);
        if (max >= ul.M(20.0f)) {
            i2 = max;
        }
        this.f = i2;
        return i2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        b32 b32Var;
        nvb nvbVar;
        float f;
        tw3 tw3Var;
        w44 w44Var;
        nvb nvbVar2;
        int max;
        w44 w44Var2;
        int measuredHeight;
        RectF rectF;
        int i;
        RectF rectF2;
        int i2;
        int i3;
        int i4;
        int i5;
        b32 b32Var2 = this.a0;
        int i6 = b32Var2.w;
        lm0 lm0Var = b32Var2.J1;
        nvb nvbVar3 = b32Var2.a;
        if (b32Var2.H1 != null) {
            dz dzVar = b32Var2.f3;
            if (dzVar.x) {
                float M = ul.M(1.0f) + dzVar.u;
                b32Var2.e(dzVar.h, -dzVar.c, dzVar.i, M, canvas);
                if (dzVar.v > 0.0f) {
                    int M2 = ul.M(24.0f);
                    float f2 = M2;
                    b32Var2.e(dzVar.h, M, i4 + M2, dzVar.u + f2, canvas);
                    b32Var2.e(i5 - M2, M, dzVar.i, dzVar.u + f2, canvas);
                }
                canvas2 = canvas;
            } else {
                b32Var2.e(dzVar.h, -dzVar.c, dzVar.i, ul.M(45.0f) + dzVar.e, canvas);
                canvas2 = canvas;
            }
            b32Var = b32Var2;
            float f3 = 1.0f - b32Var.g4;
            ry ryVar = b32Var.b4;
            dz dzVar2 = b32Var.f3;
            int measuredWidth = getMeasuredWidth();
            int w0 = svb.w0(svb.xj, nvbVar3);
            if (b32Var.q4) {
                rectF = b32Var.o4;
            } else {
                rectF = null;
            }
            RectF rectF3 = ryVar.e;
            int i7 = ryVar.b;
            f = 0.0f;
            Paint paint = ryVar.d;
            int round = Math.round(dzVar2.u);
            if (rectF == null) {
                ryVar.b(canvas2, dzVar2, measuredWidth, round);
                i2 = w0;
                i3 = round;
                i = i7;
                nvbVar = nvbVar3;
                rectF2 = rectF3;
            } else {
                float f4 = round - i7;
                float f5 = measuredWidth;
                i = i7;
                RectF rectF4 = rectF;
                nvbVar = nvbVar3;
                rectF2 = rectF3;
                i2 = w0;
                i3 = round;
                ryVar.c(canvas2, dzVar2, measuredWidth, i3, 0.0f, f4, f5, rectF.top);
                canvas2 = canvas;
                ryVar.c(canvas2, dzVar2, measuredWidth, i3, 0.0f, rectF4.bottom, f5, to9.w(45.0f, dzVar2.e, i7));
                ryVar.c(canvas2, dzVar2, measuredWidth, i3, 0.0f, rectF4.top, rectF4.left, rectF4.bottom);
                ryVar.c(canvas2, dzVar2, measuredWidth, i3, rectF4.right, rectF4.top, f5, rectF4.bottom);
            }
            int alpha = (int) (Color.alpha(i2) * f3 * dzVar2.v);
            if (alpha > 0) {
                float M3 = ul.M(20.0f) + (i3 - i);
                int M4 = ul.M(36.0f);
                rectF2.set((measuredWidth - M4) / 2.0f, M3, (measuredWidth + M4) / 2.0f, ul.M(4.0f) + M3);
                paint.setColor(i2);
                paint.setAlpha(alpha);
                canvas2.drawRoundRect(rectF2, ul.M(2.0f), ul.M(2.0f), paint);
            }
        } else {
            canvas2 = canvas;
            b32Var = b32Var2;
            nvbVar = nvbVar3;
            f = 0.0f;
        }
        super.dispatchDraw(canvas);
        if (lm0Var != null && b32Var.H.w > 0) {
            tw3 j0 = b32Var.j0();
            if (j0 != null && j0.e) {
                w44Var2 = j0.getEmojiView();
            } else {
                w44Var2 = null;
            }
            if (w44Var2 != null && ((!w44Var2.isLaidOut() || w44Var2.getHeight() <= 0) && (measuredHeight = (int) (getMeasuredHeight() - b32Var.a0)) < getMeasuredHeight())) {
                canvas2.save();
                lm0Var.setBounds(i6, measuredHeight, getMeasuredWidth() - i6, getMeasuredHeight());
                canvas2.clipPath(lm0Var.m());
                lm0Var.draw(canvas2);
                canvas2.restore();
            }
        }
        int i8 = b32Var.T.e;
        if (lm0Var != null && i8 > 0 && ul.R0(i8) > f) {
            int i9 = 0;
            while (i9 < 2) {
                if (i9 == 0) {
                    tw3Var = b32Var.N1;
                } else {
                    tw3Var = b32Var.Y1;
                }
                if (tw3Var != null) {
                    w44Var = tw3Var.getEmojiView();
                } else {
                    w44Var = null;
                }
                if (w44Var != null && w44Var.getVisibility() == 0 && (max = Math.max(getMeasuredHeight() - i8, (int) w44Var.getY())) < getMeasuredHeight()) {
                    nvbVar2 = nvbVar;
                    int r1 = svb.r1(ul.R0(i8), svb.w0(svb.zf, nvbVar2));
                    Paint paint2 = this.W;
                    paint2.setColor(r1);
                    canvas2.save();
                    lm0Var.setBounds(i6, (int) w44Var.getY(), getMeasuredWidth() - i6, getMeasuredHeight());
                    canvas2.clipPath(lm0Var.m());
                    canvas.drawRect(i6, max, getMeasuredWidth() - i6, getMeasuredHeight(), paint2);
                    canvas.restore();
                } else {
                    nvbVar2 = nvbVar;
                }
                i9++;
                canvas2 = canvas;
                nvbVar = nvbVar2;
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        b32 b32Var = this.a0;
        int i = b32Var.w;
        ata ataVar = b32Var.h2;
        dz dzVar = b32Var.f3;
        lm0 lm0Var = b32Var.J1;
        if (view instanceof p22) {
            if (view.getAlpha() > 0.0f) {
                if (dzVar.m) {
                    canvas.save();
                    b32Var.b4.a(canvas, dzVar);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
                return super.drawChild(canvas, view, j);
            }
            return false;
        } else if (view != b32Var.g2 && view != ataVar) {
            if ((view instanceof w44) && lm0Var != null) {
                canvas.save();
                lm0Var.setBounds(i, (int) view.getY(), getMeasuredWidth() - i, getMeasuredHeight());
                canvas.clipPath(lm0Var.m());
                lm0Var.draw(canvas);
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
            if (alpha < 1.0f && view != ataVar) {
                canvas.save();
                canvas.clipRect(view.getX(), (dzVar.u - b32Var.s) + ul.M(20.0f), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild3;
            }
            return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        b32 b32Var = this.a0;
        if (!b32Var.H1.v(motionEvent)) {
            if (motionEvent.getAction() == 0 && b32Var.f3.b[0] != 0) {
                if (b32Var.n(getX() + motionEvent.getX(), getY() + motionEvent.getY())) {
                    if (b32Var.H1.z()) {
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
        b32 b32Var = this.a0;
        lm0 lm0Var = b32Var.J1;
        if (lm0Var != null) {
            bz bzVar = b32Var.T;
            lm0Var.u(ul.M(29.0f), ul.M(29.0f), bzVar.i, bzVar.h, true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        b32 b32Var = this.a0;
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
        if (this.U) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setTranslationY(float f) {
        b32 b32Var = this.a0;
        v12 v12Var = b32Var.B2;
        dz dzVar = b32Var.f3;
        byte b = b32Var.E;
        if (b == 0) {
            this.V = f;
        }
        if (b == 1) {
            dzVar.t = Math.max(0.0f, -f);
        } else if (b32Var.U3 == null) {
            dzVar.t = 0.0f;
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
                v12Var.setTranslationY(((f / this.V) * v12Var.getMeasuredHeight()) + (-f));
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
