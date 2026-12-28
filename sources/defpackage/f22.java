package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
public final class f22 extends zua {
    public int a0;
    public boolean b0;
    public float c0;
    public final Paint d0;
    public final v22 e0;

    public f22(v22 v22Var, Context context) {
        super(context, null);
        this.e0 = v22Var;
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
        v22 v22Var;
        wie wieVar;
        float f;
        zx3 zx3Var;
        t54 t54Var;
        wie wieVar2;
        int max;
        t54 t54Var2;
        int measuredHeight;
        RectF rectF;
        int i;
        RectF rectF2;
        int i2;
        int i3;
        int i4;
        int i5;
        v22 v22Var2 = this.e0;
        int i6 = v22Var2.w;
        in0 in0Var = v22Var2.M1;
        wie wieVar3 = v22Var2.a;
        if (v22Var2.K1 != null) {
            yz yzVar = v22Var2.i3;
            if (yzVar.x) {
                float M = nm.M(1.0f) + yzVar.u;
                v22Var2.e(yzVar.h, -yzVar.c, yzVar.i, M, canvas);
                if (yzVar.v > 0.0f) {
                    int M2 = nm.M(24.0f);
                    float f2 = M2;
                    v22Var2.e(yzVar.h, M, i4 + M2, yzVar.u + f2, canvas);
                    v22Var2.e(i5 - M2, M, yzVar.i, yzVar.u + f2, canvas);
                }
                canvas2 = canvas;
            } else {
                v22Var2.e(yzVar.h, -yzVar.c, yzVar.i, nm.M(45.0f) + yzVar.e, canvas);
                canvas2 = canvas;
            }
            v22Var = v22Var2;
            float f3 = 1.0f - v22Var.j4;
            lz lzVar = v22Var.e4;
            yz yzVar2 = v22Var.i3;
            int measuredWidth = getMeasuredWidth();
            int u0 = aje.u0(aje.rj, wieVar3);
            if (v22Var.t4) {
                rectF = v22Var.r4;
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
                wieVar = wieVar3;
                rectF2 = rectF3;
            } else {
                float f4 = round - i7;
                float f5 = measuredWidth;
                i = i7;
                RectF rectF4 = rectF;
                wieVar = wieVar3;
                rectF2 = rectF3;
                i2 = u0;
                i3 = round;
                lzVar.c(canvas2, yzVar2, measuredWidth, i3, 0.0f, f4, f5, rectF.top);
                canvas2 = canvas;
                lzVar.c(canvas2, yzVar2, measuredWidth, i3, 0.0f, rectF4.bottom, f5, g59.v(45.0f, yzVar2.e, i7));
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
            v22Var = v22Var2;
            wieVar = wieVar3;
            f = 0.0f;
        }
        super.dispatchDraw(canvas);
        if (in0Var != null && v22Var.K.w > 0) {
            zx3 j0 = v22Var.j0();
            if (j0 != null && j0.e) {
                t54Var2 = j0.getEmojiView();
            } else {
                t54Var2 = null;
            }
            if (t54Var2 != null && ((!t54Var2.isLaidOut() || t54Var2.getHeight() <= 0) && (measuredHeight = (int) (getMeasuredHeight() - v22Var.d0)) < getMeasuredHeight())) {
                canvas2.save();
                in0Var.setBounds(i6, measuredHeight, getMeasuredWidth() - i6, getMeasuredHeight());
                canvas2.clipPath(in0Var.m());
                in0Var.draw(canvas2);
                canvas2.restore();
            }
        }
        int i8 = v22Var.W.e;
        if (in0Var != null && i8 > 0 && nm.T0(i8) > f) {
            int i9 = 0;
            while (i9 < 2) {
                if (i9 == 0) {
                    zx3Var = v22Var.Q1;
                } else {
                    zx3Var = v22Var.b2;
                }
                if (zx3Var != null) {
                    t54Var = zx3Var.getEmojiView();
                } else {
                    t54Var = null;
                }
                if (t54Var != null && t54Var.getVisibility() == 0 && (max = Math.max(getMeasuredHeight() - i8, (int) t54Var.getY())) < getMeasuredHeight()) {
                    wieVar2 = wieVar;
                    int q1 = aje.q1(nm.T0(i8), aje.u0(aje.tf, wieVar2));
                    Paint paint2 = this.d0;
                    paint2.setColor(q1);
                    canvas2.save();
                    in0Var.setBounds(i6, (int) t54Var.getY(), getMeasuredWidth() - i6, getMeasuredHeight());
                    canvas2.clipPath(in0Var.m());
                    canvas.drawRect(i6, max, getMeasuredWidth() - i6, getMeasuredHeight(), paint2);
                    canvas.restore();
                } else {
                    wieVar2 = wieVar;
                }
                i9++;
                canvas2 = canvas;
                wieVar = wieVar2;
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        v22 v22Var = this.e0;
        int i = v22Var.w;
        mta mtaVar = v22Var.k2;
        yz yzVar = v22Var.i3;
        in0 in0Var = v22Var.M1;
        if (view instanceof j22) {
            if (view.getAlpha() > 0.0f) {
                if (yzVar.m) {
                    canvas.save();
                    v22Var.e4.a(canvas, yzVar);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
                return super.drawChild(canvas, view, j);
            }
            return false;
        } else if (view != v22Var.j2 && view != mtaVar) {
            if ((view instanceof t54) && in0Var != null) {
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
            if (alpha < 1.0f && view != mtaVar) {
                canvas.save();
                canvas.clipRect(view.getX(), (yzVar.u - v22Var.s) + nm.M(20.0f), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild3;
            }
            return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        v22 v22Var = this.e0;
        if (!v22Var.K1.v(motionEvent)) {
            if (motionEvent.getAction() == 0 && v22Var.i3.b[0] != 0) {
                if (v22Var.n(getX() + motionEvent.getX(), getY() + motionEvent.getY())) {
                    if (v22Var.K1.z()) {
                        v22Var.dismiss();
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
        v22 v22Var = this.e0;
        in0 in0Var = v22Var.M1;
        if (in0Var != null) {
            wz wzVar = v22Var.W;
            in0Var.u(nm.M(29.0f), nm.M(29.0f), wzVar.i, wzVar.h, true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        v22 v22Var = this.e0;
        if (!v22Var.K1.v(motionEvent)) {
            if (!v22Var.Q && super.onTouchEvent(motionEvent)) {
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
        v22 v22Var = this.e0;
        s12 s12Var = v22Var.E2;
        yz yzVar = v22Var.i3;
        byte b = v22Var.H;
        if (b == 0) {
            this.c0 = f;
        }
        if (b == 1) {
            yzVar.t = Math.max(0.0f, -f);
        } else if (v22Var.X3 == null) {
            yzVar.t = 0.0f;
        }
        if (v22Var.H == 1) {
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            j22 j22Var = v22Var.K1;
            if (i < 0) {
                j22Var.setTranslationY(f);
                s12Var.setTranslationY(0.0f);
                f = 0.0f;
            } else {
                j22Var.setTranslationY(0.0f);
                s12Var.setTranslationY(((f / this.c0) * s12Var.getMeasuredHeight()) + (-f));
            }
            v22Var.d.invalidate();
        }
        super.setTranslationY(f + v22Var.H1);
        if (v22Var.H != 1) {
            v22Var.K1.u();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
    }
}
