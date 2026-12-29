package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
public final class g22 extends uwa {
    public int a0;
    public boolean b0;
    public float c0;
    public final Paint d0;
    public final w22 e0;

    public g22(w22 w22Var, Context context) {
        super(context, null);
        this.e0 = w22Var;
        this.d0 = new Paint();
    }

    @Override
    public final int J() {
        wz wzVar = this.e0.W;
        int i = wzVar.g - wzVar.e;
        int i2 = 0;
        int max = Math.max(0, i);
        if (max >= nm.M(20.0f)) {
            i2 = max;
        }
        this.f = i2;
        return i2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        w22 w22Var;
        ule uleVar;
        float f;
        ay3 ay3Var;
        u54 u54Var;
        ule uleVar2;
        int max;
        u54 u54Var2;
        int measuredHeight;
        RectF rectF;
        int i;
        RectF rectF2;
        int i2;
        int i3;
        int i4;
        int i5;
        w22 w22Var2 = this.e0;
        int i6 = w22Var2.w;
        in0 in0Var = w22Var2.M1;
        ule uleVar3 = w22Var2.a;
        if (w22Var2.K1 != null) {
            yz yzVar = w22Var2.i3;
            if (yzVar.x) {
                float M = nm.M(1.0f) + yzVar.u;
                w22Var2.e(yzVar.h, -yzVar.c, yzVar.i, M, canvas);
                if (yzVar.v > 0.0f) {
                    int M2 = nm.M(24.0f);
                    float f2 = M2;
                    w22Var2.e(yzVar.h, M, i4 + M2, yzVar.u + f2, canvas);
                    w22Var2.e(i5 - M2, M, yzVar.i, yzVar.u + f2, canvas);
                }
                canvas2 = canvas;
            } else {
                w22Var2.e(yzVar.h, -yzVar.c, yzVar.i, nm.M(45.0f) + yzVar.e, canvas);
                canvas2 = canvas;
            }
            w22Var = w22Var2;
            float f3 = 1.0f - w22Var.j4;
            lz lzVar = w22Var.e4;
            yz yzVar2 = w22Var.i3;
            int measuredWidth = getMeasuredWidth();
            int u0 = yle.u0(yle.rj, uleVar3);
            if (w22Var.t4) {
                rectF = w22Var.r4;
            } else {
                rectF = null;
            }
            RectF rectF3 = lzVar.e;
            int i7 = lzVar.b;
            f = 0.0f;
            Paint paint = lzVar.d;
            int round = Math.round(yzVar2.u);
            if (rectF == null) {
                lzVar.b(canvas2, yzVar2, measuredWidth, round);
                i2 = u0;
                i3 = round;
                i = i7;
                uleVar = uleVar3;
                rectF2 = rectF3;
            } else {
                float f4 = round - i7;
                float f5 = measuredWidth;
                i = i7;
                RectF rectF4 = rectF;
                uleVar = uleVar3;
                rectF2 = rectF3;
                i2 = u0;
                i3 = round;
                lzVar.c(canvas2, yzVar2, measuredWidth, i3, 0.0f, f4, f5, rectF.top);
                canvas2 = canvas;
                lzVar.c(canvas2, yzVar2, measuredWidth, i3, 0.0f, rectF4.bottom, f5, y69.v(45.0f, yzVar2.e, i7));
                lzVar.c(canvas2, yzVar2, measuredWidth, i3, 0.0f, rectF4.top, rectF4.left, rectF4.bottom);
                lzVar.c(canvas2, yzVar2, measuredWidth, i3, rectF4.right, rectF4.top, f5, rectF4.bottom);
            }
            int alpha = (int) (Color.alpha(i2) * f3 * yzVar2.v);
            if (alpha > 0) {
                float M3 = nm.M(20.0f) + (i3 - i);
                int M4 = nm.M(36.0f);
                rectF2.set((measuredWidth - M4) / 2.0f, M3, (measuredWidth + M4) / 2.0f, nm.M(4.0f) + M3);
                paint.setColor(i2);
                paint.setAlpha(alpha);
                canvas2.drawRoundRect(rectF2, nm.M(2.0f), nm.M(2.0f), paint);
            }
        } else {
            canvas2 = canvas;
            w22Var = w22Var2;
            uleVar = uleVar3;
            f = 0.0f;
        }
        super.dispatchDraw(canvas);
        if (in0Var != null && w22Var.K.w > 0) {
            ay3 j0 = w22Var.j0();
            if (j0 != null && j0.e) {
                u54Var2 = j0.getEmojiView();
            } else {
                u54Var2 = null;
            }
            if (u54Var2 != null && ((!u54Var2.isLaidOut() || u54Var2.getHeight() <= 0) && (measuredHeight = (int) (getMeasuredHeight() - w22Var.d0)) < getMeasuredHeight())) {
                canvas2.save();
                in0Var.setBounds(i6, measuredHeight, getMeasuredWidth() - i6, getMeasuredHeight());
                canvas2.clipPath(in0Var.m());
                in0Var.draw(canvas2);
                canvas2.restore();
            }
        }
        int i8 = w22Var.W.e;
        if (in0Var != null && i8 > 0 && nm.T0(i8) > f) {
            int i9 = 0;
            while (i9 < 2) {
                if (i9 == 0) {
                    ay3Var = w22Var.Q1;
                } else {
                    ay3Var = w22Var.b2;
                }
                if (ay3Var != null) {
                    u54Var = ay3Var.getEmojiView();
                } else {
                    u54Var = null;
                }
                if (u54Var != null && u54Var.getVisibility() == 0 && (max = Math.max(getMeasuredHeight() - i8, (int) u54Var.getY())) < getMeasuredHeight()) {
                    uleVar2 = uleVar;
                    int q1 = yle.q1(nm.T0(i8), yle.u0(yle.tf, uleVar2));
                    Paint paint2 = this.d0;
                    paint2.setColor(q1);
                    canvas2.save();
                    in0Var.setBounds(i6, (int) u54Var.getY(), getMeasuredWidth() - i6, getMeasuredHeight());
                    canvas2.clipPath(in0Var.m());
                    canvas.drawRect(i6, max, getMeasuredWidth() - i6, getMeasuredHeight(), paint2);
                    canvas.restore();
                } else {
                    uleVar2 = uleVar;
                }
                i9++;
                canvas2 = canvas;
                uleVar = uleVar2;
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        w22 w22Var = this.e0;
        int i = w22Var.w;
        gva gvaVar = w22Var.k2;
        yz yzVar = w22Var.i3;
        in0 in0Var = w22Var.M1;
        if (view instanceof k22) {
            if (view.getAlpha() > 0.0f) {
                if (yzVar.m) {
                    canvas.save();
                    w22Var.e4.a(canvas, yzVar);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
                return super.drawChild(canvas, view, j);
            }
            return false;
        } else if (view != w22Var.j2 && view != gvaVar) {
            if ((view instanceof u54) && in0Var != null) {
                canvas.save();
                in0Var.setBounds(i, (int) view.getY(), getMeasuredWidth() - i, getMeasuredHeight());
                canvas.clipPath(in0Var.m());
                in0Var.draw(canvas);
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
            if (alpha < 1.0f && view != gvaVar) {
                canvas.save();
                canvas.clipRect(view.getX(), (yzVar.u - w22Var.s) + nm.M(20.0f), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild3;
            }
            return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        w22 w22Var = this.e0;
        if (!w22Var.K1.v(motionEvent)) {
            if (motionEvent.getAction() == 0 && w22Var.i3.b[0] != 0) {
                if (w22Var.n(getX() + motionEvent.getX(), getY() + motionEvent.getY())) {
                    if (w22Var.K1.z()) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g22.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g22.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        w22 w22Var = this.e0;
        in0 in0Var = w22Var.M1;
        if (in0Var != null) {
            wz wzVar = w22Var.W;
            in0Var.u(nm.M(29.0f), nm.M(29.0f), wzVar.i, wzVar.h, true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        w22 w22Var = this.e0;
        if (!w22Var.K1.v(motionEvent)) {
            if (!w22Var.Q && super.onTouchEvent(motionEvent)) {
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
        w22 w22Var = this.e0;
        t12 t12Var = w22Var.E2;
        yz yzVar = w22Var.i3;
        byte b = w22Var.H;
        if (b == 0) {
            this.c0 = f;
        }
        if (b == 1) {
            yzVar.t = Math.max(0.0f, -f);
        } else if (w22Var.X3 == null) {
            yzVar.t = 0.0f;
        }
        if (w22Var.H == 1) {
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            k22 k22Var = w22Var.K1;
            if (i < 0) {
                k22Var.setTranslationY(f);
                t12Var.setTranslationY(0.0f);
                f = 0.0f;
            } else {
                k22Var.setTranslationY(0.0f);
                t12Var.setTranslationY(((f / this.c0) * t12Var.getMeasuredHeight()) + (-f));
            }
            w22Var.d.invalidate();
        }
        super.setTranslationY(f + w22Var.H1);
        if (w22Var.H != 1) {
            w22Var.K1.u();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
    }
}
