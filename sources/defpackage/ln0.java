package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
public final class ln0 extends xnc {
    private final Path W;
    public final Paint a0;
    public boolean b0;
    public boolean c0;
    public final boolean d0;
    public final o7a e0;
    public final ysb f0;
    public final lo0 g0;
    public final on0 h0;

    public ln0(on0 on0Var, Context context, o7a o7aVar, ysb ysbVar, lo0 lo0Var) {
        super(context, null);
        this.h0 = on0Var;
        this.e0 = o7aVar;
        this.f0 = ysbVar;
        this.g0 = lo0Var;
        this.W = new Path();
        this.a0 = new Paint(1);
        this.d0 = gl.P1();
    }

    @Override
    public final boolean c(MotionEvent motionEvent) {
        if (this.h0.h1.getCurrentPosition() == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        float f;
        on0 on0Var = this.h0;
        ln0 ln0Var = on0Var.h1;
        int v0 = ctb.v0(ctb.h5, this.f0);
        Paint paint = this.a0;
        paint.setColor(v0);
        if (this.b0) {
            int i3 = -gl.M(16.0f);
            lo0 lo0Var = this.g0;
            int i4 = lo0Var.j2;
            if (lo0Var.k1.getVisibility() == 0) {
                i = gl.M(16.0f) + gl.m;
            } else {
                i = 0;
            }
            int M = gl.M(10.0f) + Math.max(i3, i4 - i);
            o7a o7aVar = this.e0;
            int i5 = o7aVar.k2;
            if (o7aVar.d2.c == 1.0f) {
                i2 = gl.m;
            } else {
                i2 = 0;
            }
            int max = Math.max(0, i5 - i2);
            float abs = Math.abs(M - max);
            if (ln0Var.getCurrentPosition() == 0) {
                float positionAnimated = ln0Var.getPositionAnimated() * abs;
                if (M < max) {
                    f = M + positionAnimated;
                } else {
                    f = M - positionAnimated;
                }
            } else {
                float positionAnimated2 = (1.0f - ln0Var.getPositionAnimated()) * abs;
                if (max < M) {
                    f = max + positionAnimated2;
                } else {
                    f = max - positionAnimated2;
                }
            }
            int i6 = (int) f;
            float M2 = gl.M(14.0f);
            RectF rectF = gl.P;
            rectF.set(0.0f, i6, getWidth(), gl.M(8.0f) + getHeight());
            canvas.drawRoundRect(rectF, M2, M2, paint);
            canvas.save();
            this.W.rewind();
            this.W.addRoundRect(rectF, M2, M2, Path.Direction.CW);
            canvas.clipPath(this.W);
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        if (this.d0 || on0Var.j1) {
            canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final float getAvailableTranslationX() {
        if (!this.d0 && !this.h0.j1) {
            return super.getAvailableTranslationX();
        }
        return getMeasuredWidth();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = this.c0;
        boolean z3 = this.h0.d;
        if (z2 != z3) {
            this.c0 = z3;
            if (z3) {
                this.e0.Z0(true);
            }
        }
    }

    @Override
    public final void t() {
        this.b0 = false;
        this.h0.h1.invalidate();
    }

    @Override
    public final void v(boolean z) {
        on0 on0Var = this.h0;
        ln0 ln0Var = on0Var.h1;
        float positionAnimated = ln0Var.getPositionAnimated();
        if (positionAnimated > 0.0f && positionAnimated < 1.0f) {
            if (!this.b0) {
                this.b0 = true;
                if (on0Var.d) {
                    gl.u1(on0Var.i1.b);
                }
            }
        } else {
            this.b0 = false;
        }
        ln0Var.invalidate();
    }
}
