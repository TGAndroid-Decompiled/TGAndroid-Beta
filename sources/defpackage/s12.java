package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
public final class s12 extends sra {
    public int m0;
    public boolean n0;
    public float o0;
    public final Paint p0;
    public final j22 q0;

    public s12(j22 j22Var, Context context) {
        super(context, null);
        this.q0 = j22Var;
        this.p0 = new Paint();
    }

    @Override
    public final int Q() {
        iy iyVar = this.q0.T;
        int i = iyVar.g - iyVar.e;
        int i2 = 0;
        int max = Math.max(0, i);
        if (max >= gl.M(20.0f)) {
            i2 = max;
        }
        this.f = i2;
        return i2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        j22 j22Var;
        vsb vsbVar;
        float f;
        tv3 tv3Var;
        w34 w34Var;
        vsb vsbVar2;
        int max;
        w34 w34Var2;
        int measuredHeight;
        RectF rectF;
        int i;
        RectF rectF2;
        int i2;
        int i3;
        int i4;
        int i5;
        j22 j22Var2 = this.q0;
        int i6 = j22Var2.w;
        ul0 ul0Var = j22Var2.J1;
        vsb vsbVar3 = j22Var2.a;
        if (j22Var2.H1 != null) {
            ky kyVar = j22Var2.f3;
            if (kyVar.x) {
                float M = gl.M(1.0f) + kyVar.u;
                j22Var2.e(kyVar.h, -kyVar.c, kyVar.i, M, canvas);
                if (kyVar.v > 0.0f) {
                    int M2 = gl.M(24.0f);
                    float f2 = M2;
                    j22Var2.e(kyVar.h, M, i4 + M2, kyVar.u + f2, canvas);
                    j22Var2.e(i5 - M2, M, kyVar.i, kyVar.u + f2, canvas);
                }
                canvas2 = canvas;
            } else {
                j22Var2.e(kyVar.h, -kyVar.c, kyVar.i, gl.M(45.0f) + kyVar.e, canvas);
                canvas2 = canvas;
            }
            j22Var = j22Var2;
            float f3 = 1.0f - j22Var.g4;
            xx xxVar = j22Var.b4;
            ky kyVar2 = j22Var.f3;
            int measuredWidth = getMeasuredWidth();
            int v0 = zsb.v0(zsb.zj, vsbVar3);
            if (j22Var.q4) {
                rectF = j22Var.o4;
            } else {
                rectF = null;
            }
            RectF rectF3 = xxVar.e;
            int i7 = xxVar.b;
            f = 0.0f;
            Paint paint = xxVar.d;
            int round = Math.round(kyVar2.u);
            if (rectF == null) {
                xxVar.b(canvas2, kyVar2, measuredWidth, round);
                i2 = v0;
                i3 = round;
                i = i7;
                vsbVar = vsbVar3;
                rectF2 = rectF3;
            } else {
                float f4 = round - i7;
                float f5 = measuredWidth;
                i = i7;
                RectF rectF4 = rectF;
                vsbVar = vsbVar3;
                rectF2 = rectF3;
                i2 = v0;
                i3 = round;
                xxVar.c(canvas2, kyVar2, measuredWidth, i3, 0.0f, f4, f5, rectF.top);
                canvas2 = canvas;
                xxVar.c(canvas2, kyVar2, measuredWidth, i3, 0.0f, rectF4.bottom, f5, jm9.v(45.0f, kyVar2.e, i7));
                xxVar.c(canvas2, kyVar2, measuredWidth, i3, 0.0f, rectF4.top, rectF4.left, rectF4.bottom);
                xxVar.c(canvas2, kyVar2, measuredWidth, i3, rectF4.right, rectF4.top, f5, rectF4.bottom);
            }
            int alpha = (int) (Color.alpha(i2) * f3 * kyVar2.v);
            if (alpha > 0) {
                float M3 = gl.M(20.0f) + (i3 - i);
                int M4 = gl.M(36.0f);
                rectF2.set((measuredWidth - M4) / 2.0f, M3, (measuredWidth + M4) / 2.0f, gl.M(4.0f) + M3);
                paint.setColor(i2);
                paint.setAlpha(alpha);
                canvas2.drawRoundRect(rectF2, gl.M(2.0f), gl.M(2.0f), paint);
            }
        } else {
            canvas2 = canvas;
            j22Var = j22Var2;
            vsbVar = vsbVar3;
            f = 0.0f;
        }
        super.dispatchDraw(canvas);
        if (ul0Var != null && j22Var.H.w > 0) {
            tv3 j0 = j22Var.j0();
            if (j0 != null && j0.e) {
                w34Var2 = j0.getEmojiView();
            } else {
                w34Var2 = null;
            }
            if (w34Var2 != null && ((!w34Var2.isLaidOut() || w34Var2.getHeight() <= 0) && (measuredHeight = (int) (getMeasuredHeight() - j22Var.a0)) < getMeasuredHeight())) {
                canvas2.save();
                ul0Var.setBounds(i6, measuredHeight, getMeasuredWidth() - i6, getMeasuredHeight());
                canvas2.clipPath(ul0Var.m());
                ul0Var.draw(canvas2);
                canvas2.restore();
            }
        }
        int i8 = j22Var.T.e;
        if (ul0Var != null && i8 > 0 && gl.R0(i8) > f) {
            int i9 = 0;
            while (i9 < 2) {
                if (i9 == 0) {
                    tv3Var = j22Var.N1;
                } else {
                    tv3Var = j22Var.Y1;
                }
                if (tv3Var != null) {
                    w34Var = tv3Var.getEmojiView();
                } else {
                    w34Var = null;
                }
                if (w34Var != null && w34Var.getVisibility() == 0 && (max = Math.max(getMeasuredHeight() - i8, (int) w34Var.getY())) < getMeasuredHeight()) {
                    vsbVar2 = vsbVar;
                    int p1 = zsb.p1(gl.R0(i8), zsb.v0(zsb.zf, vsbVar2));
                    Paint paint2 = this.p0;
                    paint2.setColor(p1);
                    canvas2.save();
                    ul0Var.setBounds(i6, (int) w34Var.getY(), getMeasuredWidth() - i6, getMeasuredHeight());
                    canvas2.clipPath(ul0Var.m());
                    canvas.drawRect(i6, max, getMeasuredWidth() - i6, getMeasuredHeight(), paint2);
                    canvas.restore();
                } else {
                    vsbVar2 = vsbVar;
                }
                i9++;
                canvas2 = canvas;
                vsbVar = vsbVar2;
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        j22 j22Var = this.q0;
        int i = j22Var.w;
        hqa hqaVar = j22Var.h2;
        ky kyVar = j22Var.f3;
        ul0 ul0Var = j22Var.J1;
        if (view instanceof x12) {
            if (view.getAlpha() > 0.0f) {
                if (kyVar.m) {
                    canvas.save();
                    j22Var.b4.a(canvas, kyVar);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
                return super.drawChild(canvas, view, j);
            }
            return false;
        } else if (view != j22Var.g2 && view != hqaVar) {
            if ((view instanceof w34) && ul0Var != null) {
                canvas.save();
                ul0Var.setBounds(i, (int) view.getY(), getMeasuredWidth() - i, getMeasuredHeight());
                canvas.clipPath(ul0Var.m());
                ul0Var.draw(canvas);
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
            if (alpha < 1.0f && view != hqaVar) {
                canvas.save();
                canvas.clipRect(view.getX(), (kyVar.u - j22Var.s) + gl.M(20.0f), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild3;
            }
            return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        j22 j22Var = this.q0;
        if (!j22Var.H1.u(motionEvent)) {
            if (motionEvent.getAction() == 0 && j22Var.f3.b[0] != 0) {
                if (j22Var.n(getX() + motionEvent.getX(), getY() + motionEvent.getY())) {
                    if (j22Var.H1.z()) {
                        j22Var.dismiss();
                    }
                }
            }
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s12.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s12.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        j22 j22Var = this.q0;
        ul0 ul0Var = j22Var.J1;
        if (ul0Var != null) {
            iy iyVar = j22Var.T;
            ul0Var.u(gl.M(29.0f), gl.M(29.0f), iyVar.i, iyVar.h, true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        j22 j22Var = this.q0;
        if (!j22Var.H1.u(motionEvent)) {
            if (!j22Var.N && super.onTouchEvent(motionEvent)) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final void requestLayout() {
        if (this.n0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setTranslationY(float f) {
        j22 j22Var = this.q0;
        d12 d12Var = j22Var.B2;
        ky kyVar = j22Var.f3;
        byte b = j22Var.E;
        if (b == 0) {
            this.o0 = f;
        }
        if (b == 1) {
            kyVar.t = Math.max(0.0f, -f);
        } else if (j22Var.U3 == null) {
            kyVar.t = 0.0f;
        }
        if (j22Var.E == 1) {
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            x12 x12Var = j22Var.H1;
            if (i < 0) {
                x12Var.setTranslationY(f);
                d12Var.setTranslationY(0.0f);
                f = 0.0f;
            } else {
                x12Var.setTranslationY(0.0f);
                d12Var.setTranslationY(((f / this.o0) * d12Var.getMeasuredHeight()) + (-f));
            }
            j22Var.d.invalidate();
        }
        super.setTranslationY(f + j22Var.E1);
        if (j22Var.E != 1) {
            j22Var.H1.t();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
    }

    @Override
    public final void H(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
    }
}
