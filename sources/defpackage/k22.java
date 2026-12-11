package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
public final class k22 extends bva {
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
        fz fzVar = this.a0.T;
        int i = fzVar.g - fzVar.e;
        int i2 = 0;
        int max = Math.max(0, i);
        if (max >= am.M(20.0f)) {
            i2 = max;
        }
        this.f = i2;
        return i2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        b32 b32Var;
        ewb ewbVar;
        float f;
        vw3 vw3Var;
        y44 y44Var;
        ewb ewbVar2;
        int max;
        y44 y44Var2;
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
        rm0 rm0Var = b32Var2.J1;
        ewb ewbVar3 = b32Var2.a;
        if (b32Var2.H1 != null) {
            hz hzVar = b32Var2.f3;
            if (hzVar.x) {
                float M = am.M(1.0f) + hzVar.u;
                b32Var2.e(hzVar.h, -hzVar.c, hzVar.i, M, canvas);
                if (hzVar.v > 0.0f) {
                    int M2 = am.M(24.0f);
                    float f2 = M2;
                    b32Var2.e(hzVar.h, M, i4 + M2, hzVar.u + f2, canvas);
                    b32Var2.e(i5 - M2, M, hzVar.i, hzVar.u + f2, canvas);
                }
                canvas2 = canvas;
            } else {
                b32Var2.e(hzVar.h, -hzVar.c, hzVar.i, am.M(45.0f) + hzVar.e, canvas);
                canvas2 = canvas;
            }
            b32Var = b32Var2;
            float f3 = 1.0f - b32Var.g4;
            vy vyVar = b32Var.b4;
            hz hzVar2 = b32Var.f3;
            int measuredWidth = getMeasuredWidth();
            int w0 = jwb.w0(jwb.xj, ewbVar3);
            if (b32Var.q4) {
                rectF = b32Var.o4;
            } else {
                rectF = null;
            }
            RectF rectF3 = vyVar.e;
            int i7 = vyVar.b;
            f = 0.0f;
            Paint paint = vyVar.d;
            int round = Math.round(hzVar2.u);
            if (rectF == null) {
                vyVar.b(canvas2, hzVar2, measuredWidth, round);
                i2 = w0;
                i3 = round;
                i = i7;
                ewbVar = ewbVar3;
                rectF2 = rectF3;
            } else {
                float f4 = round - i7;
                float f5 = measuredWidth;
                i = i7;
                RectF rectF4 = rectF;
                ewbVar = ewbVar3;
                rectF2 = rectF3;
                i2 = w0;
                i3 = round;
                vyVar.c(canvas2, hzVar2, measuredWidth, i3, 0.0f, f4, f5, rectF.top);
                canvas2 = canvas;
                vyVar.c(canvas2, hzVar2, measuredWidth, i3, 0.0f, rectF4.bottom, f5, gp9.w(45.0f, hzVar2.e, i7));
                vyVar.c(canvas2, hzVar2, measuredWidth, i3, 0.0f, rectF4.top, rectF4.left, rectF4.bottom);
                vyVar.c(canvas2, hzVar2, measuredWidth, i3, rectF4.right, rectF4.top, f5, rectF4.bottom);
            }
            int alpha = (int) (Color.alpha(i2) * f3 * hzVar2.v);
            if (alpha > 0) {
                float M3 = am.M(20.0f) + (i3 - i);
                int M4 = am.M(36.0f);
                rectF2.set((measuredWidth - M4) / 2.0f, M3, (measuredWidth + M4) / 2.0f, am.M(4.0f) + M3);
                paint.setColor(i2);
                paint.setAlpha(alpha);
                canvas2.drawRoundRect(rectF2, am.M(2.0f), am.M(2.0f), paint);
            }
        } else {
            canvas2 = canvas;
            b32Var = b32Var2;
            ewbVar = ewbVar3;
            f = 0.0f;
        }
        super.dispatchDraw(canvas);
        if (rm0Var != null && b32Var.H.w > 0) {
            vw3 j0 = b32Var.j0();
            if (j0 != null && j0.e) {
                y44Var2 = j0.getEmojiView();
            } else {
                y44Var2 = null;
            }
            if (y44Var2 != null && ((!y44Var2.isLaidOut() || y44Var2.getHeight() <= 0) && (measuredHeight = (int) (getMeasuredHeight() - b32Var.a0)) < getMeasuredHeight())) {
                canvas2.save();
                rm0Var.setBounds(i6, measuredHeight, getMeasuredWidth() - i6, getMeasuredHeight());
                canvas2.clipPath(rm0Var.m());
                rm0Var.draw(canvas2);
                canvas2.restore();
            }
        }
        int i8 = b32Var.T.e;
        if (rm0Var != null && i8 > 0 && am.S0(i8) > f) {
            int i9 = 0;
            while (i9 < 2) {
                if (i9 == 0) {
                    vw3Var = b32Var.N1;
                } else {
                    vw3Var = b32Var.Y1;
                }
                if (vw3Var != null) {
                    y44Var = vw3Var.getEmojiView();
                } else {
                    y44Var = null;
                }
                if (y44Var != null && y44Var.getVisibility() == 0 && (max = Math.max(getMeasuredHeight() - i8, (int) y44Var.getY())) < getMeasuredHeight()) {
                    ewbVar2 = ewbVar;
                    int r1 = jwb.r1(am.S0(i8), jwb.w0(jwb.zf, ewbVar2));
                    Paint paint2 = this.W;
                    paint2.setColor(r1);
                    canvas2.save();
                    rm0Var.setBounds(i6, (int) y44Var.getY(), getMeasuredWidth() - i6, getMeasuredHeight());
                    canvas2.clipPath(rm0Var.m());
                    canvas.drawRect(i6, max, getMeasuredWidth() - i6, getMeasuredHeight(), paint2);
                    canvas.restore();
                } else {
                    ewbVar2 = ewbVar;
                }
                i9++;
                canvas2 = canvas;
                ewbVar = ewbVar2;
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        b32 b32Var = this.a0;
        int i = b32Var.w;
        qta qtaVar = b32Var.h2;
        hz hzVar = b32Var.f3;
        rm0 rm0Var = b32Var.J1;
        if (view instanceof p22) {
            if (view.getAlpha() > 0.0f) {
                if (hzVar.m) {
                    canvas.save();
                    b32Var.b4.a(canvas, hzVar);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
                return super.drawChild(canvas, view, j);
            }
            return false;
        } else if (view != b32Var.g2 && view != qtaVar) {
            if ((view instanceof y44) && rm0Var != null) {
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
            if (alpha < 1.0f && view != qtaVar) {
                canvas.save();
                canvas.clipRect(view.getX(), (hzVar.u - b32Var.s) + am.M(20.0f), view.getX() + view.getWidth(), view.getY() + view.getHeight());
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
        rm0 rm0Var = b32Var.J1;
        if (rm0Var != null) {
            fz fzVar = b32Var.T;
            rm0Var.u(am.M(29.0f), am.M(29.0f), fzVar.i, fzVar.h, true);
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
        hz hzVar = b32Var.f3;
        byte b = b32Var.E;
        if (b == 0) {
            this.V = f;
        }
        if (b == 1) {
            hzVar.t = Math.max(0.0f, -f);
        } else if (b32Var.U3 == null) {
            hzVar.t = 0.0f;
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
