package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
public final class ho0 extends owc {
    private final Path W;
    public final Paint a0;
    public boolean b0;
    public boolean c0;
    public final boolean d0;
    public final pda e0;
    public final k0c f0;
    public final hp0 g0;
    public final ko0 h0;

    public ho0(ko0 ko0Var, Context context, pda pdaVar, k0c k0cVar, hp0 hp0Var) {
        super(context, null);
        this.h0 = ko0Var;
        this.e0 = pdaVar;
        this.f0 = k0cVar;
        this.g0 = hp0Var;
        this.W = new Path();
        this.a0 = new Paint(1);
        this.d0 = bm.S1();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        float f;
        ko0 ko0Var = this.h0;
        ho0 ho0Var = ko0Var.h1;
        int u0 = p0c.u0(p0c.b5, this.f0);
        Paint paint = this.a0;
        paint.setColor(u0);
        if (this.b0) {
            int i3 = -bm.M(16.0f);
            hp0 hp0Var = this.g0;
            int i4 = hp0Var.j2;
            if (hp0Var.k1.getVisibility() == 0) {
                i = bm.M(16.0f) + bm.m;
            } else {
                i = 0;
            }
            int M = bm.M(10.0f) + Math.max(i3, i4 - i);
            pda pdaVar = this.e0;
            int i5 = pdaVar.k2;
            if (pdaVar.d2.c == 1.0f) {
                i2 = bm.m;
            } else {
                i2 = 0;
            }
            int max = Math.max(0, i5 - i2);
            float abs = Math.abs(M - max);
            if (ho0Var.getCurrentPosition() == 0) {
                float positionAnimated = ho0Var.getPositionAnimated() * abs;
                if (M < max) {
                    f = M + positionAnimated;
                } else {
                    f = M - positionAnimated;
                }
            } else {
                float positionAnimated2 = (1.0f - ho0Var.getPositionAnimated()) * abs;
                if (max < M) {
                    f = max + positionAnimated2;
                } else {
                    f = max - positionAnimated2;
                }
            }
            int i6 = (int) f;
            float M2 = bm.M(14.0f);
            RectF rectF = bm.P;
            rectF.set(0.0f, i6, getWidth(), bm.M(8.0f) + getHeight());
            canvas.drawRoundRect(rectF, M2, M2, paint);
            canvas.save();
            this.W.rewind();
            this.W.addRoundRect(rectF, M2, M2, Path.Direction.CW);
            canvas.clipPath(this.W);
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        if (this.d0 || ko0Var.j1) {
            canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean g(MotionEvent motionEvent) {
        if (this.h0.h1.getCurrentPosition() == 1) {
            return true;
        }
        return false;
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
                this.e0.a1(true);
            }
        }
    }

    @Override
    public final void u() {
        this.b0 = false;
        this.h0.h1.invalidate();
    }

    @Override
    public final void w(boolean z) {
        ko0 ko0Var = this.h0;
        ho0 ho0Var = ko0Var.h1;
        float positionAnimated = ho0Var.getPositionAnimated();
        if (positionAnimated > 0.0f && positionAnimated < 1.0f) {
            if (!this.b0) {
                this.b0 = true;
                if (ko0Var.d) {
                    bm.x1(ko0Var.i1.b);
                }
            }
        } else {
            this.b0 = false;
        }
        ho0Var.invalidate();
    }
}
