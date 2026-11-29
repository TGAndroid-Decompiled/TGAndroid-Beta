package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
public final class ao0 extends xlc {
    private final Path W;
    public final Paint a0;
    public boolean b0;
    public boolean c0;
    public final boolean d0;
    public final l5a e0;
    public final wqb f0;
    public final ap0 g0;
    public final do0 h0;

    public ao0(do0 do0Var, Context context, l5a l5aVar, wqb wqbVar, ap0 ap0Var) {
        super(context, null);
        this.h0 = do0Var;
        this.e0 = l5aVar;
        this.f0 = wqbVar;
        this.g0 = ap0Var;
        this.W = new Path();
        this.a0 = new Paint(1);
        this.d0 = hm.O1();
    }

    @Override
    public final boolean c(MotionEvent motionEvent) {
        if (this.h0.l1.getCurrentPosition() == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        float f;
        do0 do0Var = this.h0;
        ao0 ao0Var = do0Var.l1;
        int v0 = brb.v0(brb.h5, this.f0);
        Paint paint = this.a0;
        paint.setColor(v0);
        if (this.b0) {
            int i3 = -hm.L(16.0f);
            ap0 ap0Var = this.g0;
            int i4 = ap0Var.n2;
            if (ap0Var.o1.getVisibility() == 0) {
                i = hm.L(16.0f) + hm.m;
            } else {
                i = 0;
            }
            int L = hm.L(10.0f) + Math.max(i3, i4 - i);
            l5a l5aVar = this.e0;
            int i5 = l5aVar.o2;
            if (l5aVar.h2.c == 1.0f) {
                i2 = hm.m;
            } else {
                i2 = 0;
            }
            int max = Math.max(0, i5 - i2);
            float abs = Math.abs(L - max);
            if (ao0Var.getCurrentPosition() == 0) {
                float positionAnimated = ao0Var.getPositionAnimated() * abs;
                if (L < max) {
                    f = L + positionAnimated;
                } else {
                    f = L - positionAnimated;
                }
            } else {
                float positionAnimated2 = (1.0f - ao0Var.getPositionAnimated()) * abs;
                if (max < L) {
                    f = max + positionAnimated2;
                } else {
                    f = max - positionAnimated2;
                }
            }
            int i6 = (int) f;
            float L2 = hm.L(14.0f);
            RectF rectF = hm.P;
            rectF.set(0.0f, i6, getWidth(), hm.L(8.0f) + getHeight());
            canvas.drawRoundRect(rectF, L2, L2, paint);
            canvas.save();
            this.W.rewind();
            this.W.addRoundRect(rectF, L2, L2, Path.Direction.CW);
            canvas.clipPath(this.W);
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        if (this.d0 || do0Var.n1) {
            canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final float getAvailableTranslationX() {
        if (!this.d0 && !this.h0.n1) {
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
                this.e0.f1(true);
            }
        }
    }

    @Override
    public final void v() {
        this.b0 = false;
        this.h0.l1.invalidate();
    }

    @Override
    public final void x(boolean z) {
        do0 do0Var = this.h0;
        ao0 ao0Var = do0Var.l1;
        float positionAnimated = ao0Var.getPositionAnimated();
        if (positionAnimated > 0.0f && positionAnimated < 1.0f) {
            if (!this.b0) {
                this.b0 = true;
                if (do0Var.d) {
                    hm.t1(do0Var.m1.b);
                }
            }
        } else {
            this.b0 = false;
        }
        ao0Var.invalidate();
    }
}
