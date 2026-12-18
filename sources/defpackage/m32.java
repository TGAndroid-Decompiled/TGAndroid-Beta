package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
public final class m32 extends l4b {
    public int a0;
    public boolean b0;
    public float c0;
    public final Paint d0;
    public final d42 e0;

    public m32(d42 d42Var, Context context) {
        super(context, null);
        this.e0 = d42Var;
        this.d0 = new Paint();
    }

    @Override
    public final int J() {
        lz lzVar = this.e0.W;
        int i = lzVar.g - lzVar.e;
        int i2 = 0;
        int max = Math.max(0, i);
        if (max >= cm.M(20.0f)) {
            i2 = max;
        }
        this.f = i2;
        return i2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        d42 d42Var;
        f6c f6cVar;
        float f;
        yz3 yz3Var;
        i84 i84Var;
        f6c f6cVar2;
        int max;
        i84 i84Var2;
        int measuredHeight;
        RectF rectF;
        int i;
        RectF rectF2;
        int i2;
        int i3;
        int i4;
        int i5;
        d42 d42Var2 = this.e0;
        int i6 = d42Var2.w;
        hn0 hn0Var = d42Var2.M1;
        f6c f6cVar3 = d42Var2.a;
        if (d42Var2.K1 != null) {
            nz nzVar = d42Var2.i3;
            if (nzVar.x) {
                float M = cm.M(1.0f) + nzVar.u;
                d42Var2.e(nzVar.h, -nzVar.c, nzVar.i, M, canvas);
                if (nzVar.v > 0.0f) {
                    int M2 = cm.M(24.0f);
                    float f2 = M2;
                    d42Var2.e(nzVar.h, M, i4 + M2, nzVar.u + f2, canvas);
                    d42Var2.e(i5 - M2, M, nzVar.i, nzVar.u + f2, canvas);
                }
                canvas2 = canvas;
            } else {
                d42Var2.e(nzVar.h, -nzVar.c, nzVar.i, cm.M(45.0f) + nzVar.e, canvas);
                canvas2 = canvas;
            }
            d42Var = d42Var2;
            float f3 = 1.0f - d42Var.j4;
            bz bzVar = d42Var.e4;
            nz nzVar2 = d42Var.i3;
            int measuredWidth = getMeasuredWidth();
            int u0 = j6c.u0(j6c.rj, f6cVar3);
            if (d42Var.t4) {
                rectF = d42Var.r4;
            } else {
                rectF = null;
            }
            RectF rectF3 = bzVar.e;
            int i7 = bzVar.b;
            f = 0.0f;
            Paint paint = bzVar.d;
            int round = Math.round(nzVar2.u);
            if (rectF == null) {
                bzVar.b(canvas2, nzVar2, measuredWidth, round);
                i2 = u0;
                i3 = round;
                i = i7;
                f6cVar = f6cVar3;
                rectF2 = rectF3;
            } else {
                float f4 = round - i7;
                float f5 = measuredWidth;
                i = i7;
                RectF rectF4 = rectF;
                f6cVar = f6cVar3;
                rectF2 = rectF3;
                i2 = u0;
                i3 = round;
                bzVar.c(canvas2, nzVar2, measuredWidth, i3, 0.0f, f4, f5, rectF.top);
                canvas2 = canvas;
                bzVar.c(canvas2, nzVar2, measuredWidth, i3, 0.0f, rectF4.bottom, f5, le9.w(45.0f, nzVar2.e, i7));
                bzVar.c(canvas2, nzVar2, measuredWidth, i3, 0.0f, rectF4.top, rectF4.left, rectF4.bottom);
                bzVar.c(canvas2, nzVar2, measuredWidth, i3, rectF4.right, rectF4.top, f5, rectF4.bottom);
            }
            int alpha = (int) (Color.alpha(i2) * f3 * nzVar2.v);
            if (alpha > 0) {
                float M3 = cm.M(20.0f) + (i3 - i);
                int M4 = cm.M(36.0f);
                rectF2.set((measuredWidth - M4) / 2.0f, M3, (measuredWidth + M4) / 2.0f, cm.M(4.0f) + M3);
                paint.setColor(i2);
                paint.setAlpha(alpha);
                canvas2.drawRoundRect(rectF2, cm.M(2.0f), cm.M(2.0f), paint);
            }
        } else {
            canvas2 = canvas;
            d42Var = d42Var2;
            f6cVar = f6cVar3;
            f = 0.0f;
        }
        super.dispatchDraw(canvas);
        if (hn0Var != null && d42Var.K.w > 0) {
            yz3 i0 = d42Var.i0();
            if (i0 != null && i0.e) {
                i84Var2 = i0.getEmojiView();
            } else {
                i84Var2 = null;
            }
            if (i84Var2 != null && ((!i84Var2.isLaidOut() || i84Var2.getHeight() <= 0) && (measuredHeight = (int) (getMeasuredHeight() - d42Var.d0)) < getMeasuredHeight())) {
                canvas2.save();
                hn0Var.setBounds(i6, measuredHeight, getMeasuredWidth() - i6, getMeasuredHeight());
                canvas2.clipPath(hn0Var.m());
                hn0Var.draw(canvas2);
                canvas2.restore();
            }
        }
        int i8 = d42Var.W.e;
        if (hn0Var != null && i8 > 0 && cm.S0(i8) > f) {
            int i9 = 0;
            while (i9 < 2) {
                if (i9 == 0) {
                    yz3Var = d42Var.Q1;
                } else {
                    yz3Var = d42Var.b2;
                }
                if (yz3Var != null) {
                    i84Var = yz3Var.getEmojiView();
                } else {
                    i84Var = null;
                }
                if (i84Var != null && i84Var.getVisibility() == 0 && (max = Math.max(getMeasuredHeight() - i8, (int) i84Var.getY())) < getMeasuredHeight()) {
                    f6cVar2 = f6cVar;
                    int p1 = j6c.p1(cm.S0(i8), j6c.u0(j6c.tf, f6cVar2));
                    Paint paint2 = this.d0;
                    paint2.setColor(p1);
                    canvas2.save();
                    hn0Var.setBounds(i6, (int) i84Var.getY(), getMeasuredWidth() - i6, getMeasuredHeight());
                    canvas2.clipPath(hn0Var.m());
                    canvas.drawRect(i6, max, getMeasuredWidth() - i6, getMeasuredHeight(), paint2);
                    canvas.restore();
                } else {
                    f6cVar2 = f6cVar;
                }
                i9++;
                canvas2 = canvas;
                f6cVar = f6cVar2;
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        d42 d42Var = this.e0;
        int i = d42Var.w;
        z2b z2bVar = d42Var.k2;
        nz nzVar = d42Var.i3;
        hn0 hn0Var = d42Var.M1;
        if (view instanceof r32) {
            if (view.getAlpha() > 0.0f) {
                if (nzVar.m) {
                    canvas.save();
                    d42Var.e4.a(canvas, nzVar);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
                return super.drawChild(canvas, view, j);
            }
            return false;
        } else if (view != d42Var.j2 && view != z2bVar) {
            if ((view instanceof i84) && hn0Var != null) {
                canvas.save();
                hn0Var.setBounds(i, (int) view.getY(), getMeasuredWidth() - i, getMeasuredHeight());
                canvas.clipPath(hn0Var.m());
                hn0Var.draw(canvas);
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
            if (alpha < 1.0f && view != z2bVar) {
                canvas.save();
                canvas.clipRect(view.getX(), (nzVar.u - d42Var.s) + cm.M(20.0f), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                boolean drawChild3 = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild3;
            }
            return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        d42 d42Var = this.e0;
        if (!d42Var.K1.v(motionEvent)) {
            if (motionEvent.getAction() == 0 && d42Var.i3.b[0] != 0) {
                if (d42Var.n(getX() + motionEvent.getX(), getY() + motionEvent.getY())) {
                    if (d42Var.K1.z()) {
                        d42Var.dismiss();
                    }
                }
            }
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m32.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m32.onMeasure(int, int):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        d42 d42Var = this.e0;
        hn0 hn0Var = d42Var.M1;
        if (hn0Var != null) {
            lz lzVar = d42Var.W;
            hn0Var.u(cm.M(29.0f), cm.M(29.0f), lzVar.i, lzVar.h, true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        d42 d42Var = this.e0;
        if (!d42Var.K1.v(motionEvent)) {
            if (!d42Var.Q && super.onTouchEvent(motionEvent)) {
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
        d42 d42Var = this.e0;
        x22 x22Var = d42Var.E2;
        nz nzVar = d42Var.i3;
        byte b = d42Var.H;
        if (b == 0) {
            this.c0 = f;
        }
        if (b == 1) {
            nzVar.t = Math.max(0.0f, -f);
        } else if (d42Var.X3 == null) {
            nzVar.t = 0.0f;
        }
        if (d42Var.H == 1) {
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            r32 r32Var = d42Var.K1;
            if (i < 0) {
                r32Var.setTranslationY(f);
                x22Var.setTranslationY(0.0f);
                f = 0.0f;
            } else {
                r32Var.setTranslationY(0.0f);
                x22Var.setTranslationY(((f / this.c0) * x22Var.getMeasuredHeight()) + (-f));
            }
            d42Var.d.invalidate();
        }
        super.setTranslationY(f + d42Var.H1);
        if (d42Var.H != 1) {
            d42Var.K1.u();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
    }
}
