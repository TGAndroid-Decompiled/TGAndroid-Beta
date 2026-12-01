package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
public final class qp9 extends so9 implements Drawable.Callback {
    public final ffc Z;
    public final int a0;
    public final int b0;
    public final int c0;
    public final int d0;
    public gpf e0;
    public Bitmap f0;

    public qp9(wp9 wp9Var, Rect rect, int i, int i2, int i3) {
        super(wp9Var, rect, i);
        this.c0 = i2;
        this.d0 = i3;
        ffc ffcVar = new ffc();
        this.Z = ffcVar;
        ffcVar.setCallback(this);
        ffcVar.n = ue6.M0(2131743478, null);
        ffcVar.o = ue6.M0(2131743479, null);
        ffcVar.p = ue6.M0(2131743473, null);
        ffcVar.j = new r89(wp9Var, (byte) 17);
        int i4 = this.c;
        this.a0 = i4;
        this.b0 = ffcVar.a(i4);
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
            wp9 wp9Var = this.a;
            if (wp9Var.s || wp9Var.u) {
                i = gl.V1(Math.max(0.0f, Math.min(1.0f, fd2Var.L1)), this.S, this.Q);
                return i;
            }
        }
        i = this.Q;
        return i;
    }

    public final float k0(fd2 fd2Var) {
        if (fd2Var != null) {
            wp9 wp9Var = this.a;
            if (wp9Var.s || wp9Var.u) {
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
        ffc ffcVar = this.Z;
        ffcVar.setBounds(i, i2, this.a0 + i, this.b0 + i2);
        ffcVar.draw(canvas);
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
