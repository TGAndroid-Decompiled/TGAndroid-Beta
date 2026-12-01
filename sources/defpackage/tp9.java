package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
public final class tp9 extends vo9 implements Drawable.Callback {
    public final ifc Z;
    public final int a0;
    public final int b0;
    public final int c0;
    public final int d0;
    public jpf e0;
    public Bitmap f0;

    public tp9(zp9 zp9Var, Rect rect, int i, int i2, int i3) {
        super(zp9Var, rect, i);
        this.c0 = i2;
        this.d0 = i3;
        ifc ifcVar = new ifc();
        this.Z = ifcVar;
        ifcVar.setCallback(this);
        ifcVar.n = ve6.M0(2131743478, null);
        ifcVar.o = ve6.M0(2131743479, null);
        ifcVar.p = ve6.M0(2131743473, null);
        ifcVar.j = new ba9(zp9Var, (byte) 15);
        int i4 = this.c;
        this.a0 = i4;
        this.b0 = ifcVar.a(i4);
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
            zp9 zp9Var = this.a;
            if (zp9Var.s || zp9Var.u) {
                i = gl.V1(Math.max(0.0f, Math.min(1.0f, fd2Var.L1)), this.S, this.Q);
                return i;
            }
        }
        i = this.Q;
        return i;
    }

    public final float k0(fd2 fd2Var) {
        if (fd2Var != null) {
            zp9 zp9Var = this.a;
            if (zp9Var.s || zp9Var.u) {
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
        ifc ifcVar = this.Z;
        ifcVar.setBounds(i, i2, this.a0 + i, this.b0 + i2);
        ifcVar.draw(canvas);
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
