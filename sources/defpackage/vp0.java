package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
public final class vp0 extends fpe {
    private final Path c0;
    public final Paint d0;
    public boolean e0;
    public boolean f0;
    public final boolean g0;
    public final yka h0;
    public final krd i0;
    public final vq0 j0;
    public final yp0 k0;

    public vp0(yp0 yp0Var, Context context, yka ykaVar, krd krdVar, vq0 vq0Var) {
        super(context, null);
        this.k0 = yp0Var;
        this.h0 = ykaVar;
        this.i0 = krdVar;
        this.j0 = vq0Var;
        this.c0 = new Path();
        this.d0 = new Paint(1);
        this.g0 = an.S1();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        float f;
        yp0 yp0Var = this.k0;
        vp0 vp0Var = yp0Var.k1;
        int u0 = ord.u0(ord.b5, this.i0);
        Paint paint = this.d0;
        paint.setColor(u0);
        if (this.e0) {
            int i3 = -an.M(16.0f);
            vq0 vq0Var = this.j0;
            int i4 = vq0Var.m2;
            if (vq0Var.n1.getVisibility() == 0) {
                i = an.M(16.0f) + an.m;
            } else {
                i = 0;
            }
            int M = an.M(10.0f) + Math.max(i3, i4 - i);
            yka ykaVar = this.h0;
            int i5 = ykaVar.n2;
            if (ykaVar.g2.c == 1.0f) {
                i2 = an.m;
            } else {
                i2 = 0;
            }
            int max = Math.max(0, i5 - i2);
            float abs = Math.abs(M - max);
            if (vp0Var.getCurrentPosition() == 0) {
                float positionAnimated = vp0Var.getPositionAnimated() * abs;
                if (M < max) {
                    f = M + positionAnimated;
                } else {
                    f = M - positionAnimated;
                }
            } else {
                float positionAnimated2 = (1.0f - vp0Var.getPositionAnimated()) * abs;
                if (max < M) {
                    f = max + positionAnimated2;
                } else {
                    f = max - positionAnimated2;
                }
            }
            int i6 = (int) f;
            float M2 = an.M(14.0f);
            RectF rectF = an.P;
            rectF.set(0.0f, i6, getWidth(), an.M(8.0f) + getHeight());
            canvas.drawRoundRect(rectF, M2, M2, paint);
            canvas.save();
            this.c0.rewind();
            this.c0.addRoundRect(rectF, M2, M2, Path.Direction.CW);
            canvas.clipPath(this.c0);
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        if (this.g0 || yp0Var.m1) {
            canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean f(MotionEvent motionEvent) {
        if (this.k0.k1.getCurrentPosition() == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final float getAvailableTranslationX() {
        if (!this.g0 && !this.k0.m1) {
            return super.getAvailableTranslationX();
        }
        return getMeasuredWidth();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = this.f0;
        boolean z3 = this.k0.d;
        if (z2 != z3) {
            this.f0 = z3;
            if (z3) {
                this.h0.a1(true);
            }
        }
    }

    @Override
    public final void t() {
        this.e0 = false;
        this.k0.k1.invalidate();
    }

    @Override
    public final void v(boolean z) {
        yp0 yp0Var = this.k0;
        vp0 vp0Var = yp0Var.k1;
        float positionAnimated = vp0Var.getPositionAnimated();
        if (positionAnimated > 0.0f && positionAnimated < 1.0f) {
            if (!this.e0) {
                this.e0 = true;
                if (yp0Var.d) {
                    an.x1(yp0Var.l1.b);
                }
            }
        } else {
            this.e0 = false;
        }
        vp0Var.invalidate();
    }
}
