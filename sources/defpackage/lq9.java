package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
public final class lq9 extends np9 implements Drawable.Callback {
    public final fgc Z;
    public final int a0;
    public final int b0;
    public final int c0;
    public final int d0;
    public jqf e0;
    public Bitmap f0;

    public lq9(rq9 rq9Var, Rect rect, int i, int i2, int i3) {
        super(rq9Var, rect, i);
        this.c0 = i2;
        this.d0 = i3;
        fgc fgcVar = new fgc();
        this.Z = fgcVar;
        fgcVar.setCallback(this);
        fgcVar.n = qf6.M0(2131743470, null);
        fgcVar.o = qf6.M0(2131743471, null);
        fgcVar.p = qf6.M0(2131743465, null);
        fgcVar.j = new n99(rq9Var, (byte) 17);
        int i4 = this.c;
        this.a0 = i4;
        this.b0 = fgcVar.a(i4);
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

    public final float j0(td2 td2Var) {
        int i;
        if (td2Var != null) {
            rq9 rq9Var = this.a;
            if (rq9Var.s || rq9Var.u) {
                i = pl.W1(Math.max(0.0f, Math.min(1.0f, td2Var.L1)), this.S, this.Q);
                return i;
            }
        }
        i = this.Q;
        return i;
    }

    public final float k0(td2 td2Var) {
        if (td2Var != null) {
            rq9 rq9Var = this.a;
            if (rq9Var.s || rq9Var.u) {
                return pl.T1(this.R, this.P, Math.max(0.0f, Math.min(1.0f, td2Var.L1)));
            }
        }
        return this.P;
    }

    @Override
    public final void r(Canvas canvas) {
        Rect rect = this.b;
        int i = rect.left;
        int i2 = rect.top;
        fgc fgcVar = this.Z;
        fgcVar.setBounds(i, i2, this.a0 + i, this.b0 + i2);
        fgcVar.draw(canvas);
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
