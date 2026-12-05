package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
public final class pr9 extends rq9 implements Drawable.Callback {
    public final uhc Z;
    public final int a0;
    public final int b0;
    public final int c0;
    public final int d0;
    public yrf e0;
    public Bitmap f0;

    public pr9(vr9 vr9Var, Rect rect, int i, int i2, int i3) {
        super(vr9Var, rect, i);
        this.c0 = i2;
        this.d0 = i3;
        uhc uhcVar = new uhc();
        this.Z = uhcVar;
        uhcVar.setCallback(this);
        uhcVar.n = ag6.M0(2131743427, null);
        uhcVar.o = ag6.M0(2131743428, null);
        uhcVar.p = ag6.M0(2131743422, null);
        uhcVar.j = new l79(vr9Var, (byte) 21);
        int i4 = this.c;
        this.a0 = i4;
        this.b0 = uhcVar.a(i4);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.b0 + rect.bottom;
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        View view = this.Y;
        if (view != null) {
            return this.Z.i.a(view, motionEvent);
        }
        return false;
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    public final float j0(sd2 sd2Var) {
        int i;
        if (sd2Var != null) {
            vr9 vr9Var = this.a;
            if (vr9Var.s || vr9Var.u) {
                i = pl.W1(Math.max(0.0f, Math.min(1.0f, sd2Var.L1)), this.S, this.Q);
                return i;
            }
        }
        i = this.Q;
        return i;
    }

    public final float k0(sd2 sd2Var) {
        if (sd2Var != null) {
            vr9 vr9Var = this.a;
            if (vr9Var.s || vr9Var.u) {
                return pl.T1(this.R, this.P, Math.max(0.0f, Math.min(1.0f, sd2Var.L1)));
            }
        }
        return this.P;
    }

    @Override
    public final void r(Canvas canvas) {
        Rect rect = this.b;
        int i = rect.left;
        int i2 = rect.top;
        uhc uhcVar = this.Z;
        uhcVar.setBounds(i, i2, this.a0 + i, this.b0 + i2);
        uhcVar.draw(canvas);
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
