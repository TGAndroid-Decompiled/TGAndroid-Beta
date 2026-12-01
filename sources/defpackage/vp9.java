package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
public final class vp9 extends xo9 implements Drawable.Callback {
    public final kfc Z;
    public final int a0;
    public final int b0;
    public final int c0;
    public final int d0;
    public kpf e0;
    public Bitmap f0;

    public vp9(bq9 bq9Var, Rect rect, int i, int i2, int i3) {
        super(bq9Var, rect, i);
        this.c0 = i2;
        this.d0 = i3;
        kfc kfcVar = new kfc();
        this.Z = kfcVar;
        kfcVar.setCallback(this);
        kfcVar.n = ue6.M0(2131743476, null);
        kfcVar.o = ue6.M0(2131743477, null);
        kfcVar.p = ue6.M0(2131743471, null);
        kfcVar.j = new v89(bq9Var, (byte) 17);
        int i4 = this.c;
        this.a0 = i4;
        this.b0 = kfcVar.a(i4);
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

    public final float j0(fd2 fd2Var) {
        int i;
        if (fd2Var != null) {
            bq9 bq9Var = this.a;
            if (bq9Var.s || bq9Var.u) {
                i = gl.V1(Math.max(0.0f, Math.min(1.0f, fd2Var.L1)), this.S, this.Q);
                return i;
            }
        }
        i = this.Q;
        return i;
    }

    public final float k0(fd2 fd2Var) {
        if (fd2Var != null) {
            bq9 bq9Var = this.a;
            if (bq9Var.s || bq9Var.u) {
                return gl.S1(this.R, this.P, Math.max(0.0f, Math.min(1.0f, fd2Var.L1)));
            }
        }
        return this.P;
    }

    @Override
    public final void r(Canvas canvas) {
        Rect rect = this.b;
        int i = rect.left;
        int i2 = rect.top;
        kfc kfcVar = this.Z;
        kfcVar.setBounds(i, i2, this.a0 + i, this.b0 + i2);
        kfcVar.draw(canvas);
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
