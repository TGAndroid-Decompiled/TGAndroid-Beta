package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
public final class so0 extends urf {
    private final Path c0;
    public final Paint d0;
    public boolean e0;
    public boolean f0;
    public final boolean g0;
    public final q6a h0;
    public final wue i0;
    public final rp0 j0;
    public final uo0 k0;

    public so0(uo0 uo0Var, Context context, q6a q6aVar, wue wueVar, rp0 rp0Var) {
        super(context, null);
        this.k0 = uo0Var;
        this.h0 = q6aVar;
        this.i0 = wueVar;
        this.j0 = rp0Var;
        this.c0 = new Path();
        this.d0 = new Paint(1);
        this.g0 = pm.S1();
    }

    @Override
    public final boolean c(MotionEvent motionEvent) {
        if (this.k0.k1.getCurrentPosition() == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        float f;
        uo0 uo0Var = this.k0;
        so0 so0Var = uo0Var.k1;
        int u0 = ave.u0(ave.b5, this.i0);
        Paint paint = this.d0;
        paint.setColor(u0);
        if (this.e0) {
            int i3 = -pm.M(16.0f);
            rp0 rp0Var = this.j0;
            int i4 = rp0Var.m2;
            if (rp0Var.n1.getVisibility() == 0) {
                i = pm.M(16.0f) + pm.m;
            } else {
                i = 0;
            }
            int M = pm.M(10.0f) + Math.max(i3, i4 - i);
            q6a q6aVar = this.h0;
            int i5 = q6aVar.n2;
            if (q6aVar.g2.c == 1.0f) {
                i2 = pm.m;
            } else {
                i2 = 0;
            }
            int max = Math.max(0, i5 - i2);
            float abs = Math.abs(M - max);
            if (so0Var.getCurrentPosition() == 0) {
                float positionAnimated = so0Var.getPositionAnimated() * abs;
                if (M < max) {
                    f = M + positionAnimated;
                } else {
                    f = M - positionAnimated;
                }
            } else {
                float positionAnimated2 = (1.0f - so0Var.getPositionAnimated()) * abs;
                if (max < M) {
                    f = max + positionAnimated2;
                } else {
                    f = max - positionAnimated2;
                }
            }
            int i6 = (int) f;
            float M2 = pm.M(14.0f);
            RectF rectF = pm.P;
            rectF.set(0.0f, i6, getWidth(), pm.M(8.0f) + getHeight());
            canvas.drawRoundRect(rectF, M2, M2, paint);
            canvas.save();
            this.c0.rewind();
            this.c0.addRoundRect(rectF, M2, M2, Path.Direction.CW);
            canvas.clipPath(this.c0);
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        if (this.g0 || uo0Var.m1) {
            canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        }
        super.dispatchDraw(canvas);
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
    public final void s() {
        this.e0 = false;
        this.k0.k1.invalidate();
    }

    @Override
    public final void u(boolean z) {
        uo0 uo0Var = this.k0;
        so0 so0Var = uo0Var.k1;
        float positionAnimated = so0Var.getPositionAnimated();
        if (positionAnimated > 0.0f && positionAnimated < 1.0f) {
            if (!this.e0) {
                this.e0 = true;
                if (uo0Var.d) {
                    pm.x1(uo0Var.l1.b);
                }
            }
        } else {
            this.e0 = false;
        }
        so0Var.invalidate();
    }
}
