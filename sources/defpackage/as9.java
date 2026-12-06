package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
public final class as9 extends cr9 implements Drawable.Callback {
    public final bic Z;
    public final int a0;
    public final int b0;
    public final int c0;
    public final int d0;
    public esf e0;
    public Bitmap f0;

    public as9(gs9 gs9Var, Rect rect, int i, int i2, int i3) {
        super(gs9Var, rect, i);
        this.c0 = i2;
        this.d0 = i3;
        bic bicVar = new bic();
        this.Z = bicVar;
        bicVar.setCallback(this);
        bicVar.n = fg6.M0(2131743428, null);
        bicVar.o = fg6.M0(2131743429, null);
        bicVar.p = fg6.M0(2131743423, null);
        bicVar.j = new u79(gs9Var, (byte) 21);
        int i4 = this.c;
        this.a0 = i4;
        this.b0 = bicVar.a(i4);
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

    public final float j0(xd2 xd2Var) {
        int i;
        if (xd2Var != null) {
            gs9 gs9Var = this.a;
            if (gs9Var.s || gs9Var.u) {
                i = ul.W1(Math.max(0.0f, Math.min(1.0f, xd2Var.L1)), this.S, this.Q);
                return i;
            }
        }
        i = this.Q;
        return i;
    }

    public final float k0(xd2 xd2Var) {
        if (xd2Var != null) {
            gs9 gs9Var = this.a;
            if (gs9Var.s || gs9Var.u) {
                return ul.T1(this.R, this.P, Math.max(0.0f, Math.min(1.0f, xd2Var.L1)));
            }
        }
        return this.P;
    }

    @Override
    public final void r(Canvas canvas) {
        Rect rect = this.b;
        int i = rect.left;
        int i2 = rect.top;
        bic bicVar = this.Z;
        bicVar.setBounds(i, i2, this.a0 + i, this.b0 + i2);
        bicVar.draw(canvas);
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
