package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
public final class vs9 extends xr9 implements Drawable.Callback {
    public final vic Z;
    public final int a0;
    public final int b0;
    public final int c0;
    public final int d0;
    public xsf e0;
    public Bitmap f0;

    public vs9(bt9 bt9Var, Rect rect, int i, int i2, int i3) {
        super(bt9Var, rect, i);
        this.c0 = i2;
        this.d0 = i3;
        vic vicVar = new vic();
        this.Z = vicVar;
        vicVar.setCallback(this);
        vicVar.n = kh6.M0(2131743419, null);
        vicVar.o = kh6.M0(2131743420, null);
        vicVar.p = kh6.M0(2131743414, null);
        vicVar.j = new o39(bt9Var, (byte) 27);
        int i4 = this.c;
        this.a0 = i4;
        this.b0 = vicVar.a(i4);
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

    public final float j0(ce2 ce2Var) {
        int i;
        if (ce2Var != null) {
            bt9 bt9Var = this.a;
            if (bt9Var.s || bt9Var.u) {
                i = bm.X1(Math.max(0.0f, Math.min(1.0f, ce2Var.L1)), this.S, this.Q);
                return i;
            }
        }
        i = this.Q;
        return i;
    }

    public final float k0(ce2 ce2Var) {
        if (ce2Var != null) {
            bt9 bt9Var = this.a;
            if (bt9Var.s || bt9Var.u) {
                return bm.U1(this.R, this.P, Math.max(0.0f, Math.min(1.0f, ce2Var.L1)));
            }
        }
        return this.P;
    }

    @Override
    public final void r(Canvas canvas) {
        Rect rect = this.b;
        int i = rect.left;
        int i2 = rect.top;
        vic vicVar = this.Z;
        vicVar.setBounds(i, i2, this.a0 + i, this.b0 + i2);
        vicVar.draw(canvas);
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
