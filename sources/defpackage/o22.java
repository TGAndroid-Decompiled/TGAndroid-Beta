package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
public final class o22 extends hva {
    public int T;
    public boolean U;
    public float V;
    public final Paint W;
    public final f32 a0;

    public o22(f32 f32Var, Context context) {
        super(context, null);
        this.a0 = f32Var;
        this.W = new Paint();
    }

    @Override
    public final int J() {
        hz hzVar = this.a0.T;
        int i = hzVar.g - hzVar.e;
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
        f32 f32Var;
        iwb iwbVar;
        float f;
        xw3 xw3Var;
        a54 a54Var;
        iwb iwbVar2;
        int max;
        a54 a54Var2;
        int measuredHeight;
        RectF rectF;
        int i;
        RectF rectF2;
        int i2;
        int i3;
        int i4;
        int i5;
        f32 f32Var2 = this.a0;
        int i6 = f32Var2.w;
        qm0 qm0Var = f32Var2.J1;
        iwb iwbVar3 = f32Var2.a;
        if (f32Var2.H1 != null) {
            jz jzVar = f32Var2.f3;
            if (jzVar.x) {
                float M = bm.M(1.0f) + jzVar.u;
                f32Var2.e(jzVar.h, -jzVar.c, jzVar.i, M, canvas);
                if (jzVar.v > 0.0f) {
                    int M2 = bm.M(24.0f);
                    float f2 = M2;
                    f32Var2.e(jzVar.h, M, i4 + M2, jzVar.u + f2, canvas);
                    f32Var2.e(i5 - M2, M, jzVar.i, jzVar.u + f2, canvas);
                }
                canvas2 = canvas;
            } else {
                f32Var2.e(jzVar.h, -jzVar.c, jzVar.i, bm.M(45.0f) + jzVar.e, canvas);
                canvas2 = canvas;
            }
            f32Var = f32Var2;
            float f3 = 1.0f - f32Var.g4;
            wy wyVar = f32Var.b4;
            jz jzVar2 = f32Var.f3;
            int measuredWidth = getMeasuredWidth();
            int w0 = nwb.w0(nwb.xj, iwbVar3);
            if (f32Var.q4) {
                rectF = f32Var.o4;
            } else {
                rectF = null;
            }
            RectF rectF3 = wyVar.e;
            int i7 = wyVar.b;
            f = 0.0f;
            Paint paint = wyVar.d;
            int round = Math.round(jzVar2.u);
            if (rectF == null) {
                wyVar.b(canvas2, jzVar2, measuredWidth, round);
                i2 = w0;
                i3 = round;
                i = i7;
                iwbVar = iwbVar3;
                rectF2 = rectF3;
            } else {
                float f4 = round - i7;
                float f5 = measuredWidth;
                i = i7;
                RectF rectF4 = rectF;
                iwbVar = iwbVar3;
                rectF2 = rectF3;
                i2 = w0;
                i3 = round;
                wyVar.c(canvas2, jzVar2, measuredWidth, i3, 0.0f, f4, f5, rectF.top);
                canvas2 = canvas;
                wyVar.c(canvas2, jzVar2, measuredWidth, i3, 0.0f, rectF4.bottom, f5, op9.w(45.0f, jzVar2.e, i7));
                wyVar.c(canvas2, jzVar2, measuredWidth, i3, 0.0f, rectF4.top, rectF4.left, rectF4.bottom);
                wyVar.c(canvas2, jzVar2, measuredWidth, i3, rectF4.right, rectF4.top, f5, rectF4.bottom);
            }
            int alpha = (int) (Color.alpha(i2) * f3 * jzVar2.v);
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
            f32Var = f32Var2;
            iwbVar = iwbVar3;
            f = 0.0f;
        }
        super.dispatchDraw(canvas);
        if (qm0Var != null && f32Var.H.w > 0) {
            xw3 j0 = f32Var.j0();
            if (j0 != null && j0.e) {
                a54Var2 = j0.getEmojiView();
            } else {
                a54Var2 = null;
            }
            if (a54Var2 != null && ((!a54Var2.isLaidOut() || a54Var2.getHeight() <= 0) && (measuredHeight = (int) (getMeasuredHeight() - f32Var.a0)) < getMeasuredHeight())) {
                canvas2.save();
                qm0Var.setBounds(i6, measuredHeight, getMeasuredWidth() - i6, getMeasuredHeight());
                canvas2.clipPath(qm0Var.m());
                qm0Var.draw(canvas2);
                canvas2.restore();
            }
        }
        int i8 = f32Var.T.e;
        if (qm0Var != null && i8 > 0 && bm.S0(i8) > f) {
            int i9 = 0;
            while (i9 < 2) {
                if (i9 == 0) {
                    xw3Var = f32Var.N1;
                } else {
                    xw3Var = f32Var.Y1;
                }
                if (xw3Var != null) {
                    a54Var = xw3Var.getEmojiView();
                } else {
                    a54Var = null;
                }
                if (a54Var != null && a54Var.getVisibility() == 0 && (max = Math.max(getMeasuredHeight() - i8, (int) a54Var.getY())) < getMeasuredHeight()) {
                    iwbVar2 = iwbVar;
                    int r1 = nwb.r1(bm.S0(i8), nwb.w0(nwb.zf, iwbVar2));
                    Paint paint2 = this.W;
                    paint2.setColor(r1);
                    canvas2.save();
                    qm0Var.setBounds(i6, (int) a54Var.getY(), getMeasuredWidth() - i6, getMeasuredHeight());
                    canvas2.clipPath(qm0Var.m());
                    canvas.drawRect(i6, max, getMeasuredWidth() - i6, getMeasuredHeight(), paint2);
                    canvas.restore();
                } else {
                    iwbVar2 = iwbVar;
                }
                i9++;
                canvas2 = canvas;
                iwbVar = iwbVar2;
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        f32 f32Var = this.a0;
        int i = f32Var.w;
        xta xtaVar = f32Var.h2;
        jz jzVar = f32Var.f3;
        qm0 qm0Var = f32Var.J1;
        if (view instanceof t22) {
            if (view.getAlpha() > 0.0f) {
                if (jzVar.m) {
                    canvas.save();
                    f32Var.b4.a(canvas, jzVar);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
                return super.drawChild(canvas, view, j);
            }
            return false;
        } else if (view != f32Var.g2 && view != xtaVar) {
            if ((view instanceof a54) && qm0Var != null) {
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
            if (alpha < 1.0f && view != xtaVar) {
                canvas.save();
                canvas.clipRect(view.getX(), (jzVar.u - f32Var.s) + bm.M(20.0f), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild3;
            }
            return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        f32 f32Var = this.a0;
        if (!f32Var.H1.v(motionEvent)) {
            if (motionEvent.getAction() == 0 && f32Var.f3.b[0] != 0) {
                if (f32Var.n(getX() + motionEvent.getX(), getY() + motionEvent.getY())) {
                    if (f32Var.H1.z()) {
                        f32Var.dismiss();
                    }
                }
            }
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o22.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o22.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        f32 f32Var = this.a0;
        qm0 qm0Var = f32Var.J1;
        if (qm0Var != null) {
            hz hzVar = f32Var.T;
            qm0Var.u(bm.M(29.0f), bm.M(29.0f), hzVar.i, hzVar.h, true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        f32 f32Var = this.a0;
        if (!f32Var.H1.v(motionEvent)) {
            if (!f32Var.N && super.onTouchEvent(motionEvent)) {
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
        f32 f32Var = this.a0;
        z12 z12Var = f32Var.B2;
        jz jzVar = f32Var.f3;
        byte b = f32Var.E;
        if (b == 0) {
            this.V = f;
        }
        if (b == 1) {
            jzVar.t = Math.max(0.0f, -f);
        } else if (f32Var.U3 == null) {
            jzVar.t = 0.0f;
        }
        if (f32Var.E == 1) {
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            t22 t22Var = f32Var.H1;
            if (i < 0) {
                t22Var.setTranslationY(f);
                z12Var.setTranslationY(0.0f);
                f = 0.0f;
            } else {
                t22Var.setTranslationY(0.0f);
                z12Var.setTranslationY(((f / this.V) * z12Var.getMeasuredHeight()) + (-f));
            }
            f32Var.d.invalidate();
        }
        super.setTranslationY(f + f32Var.E1);
        if (f32Var.E != 1) {
            f32Var.H1.u();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
    }
}
