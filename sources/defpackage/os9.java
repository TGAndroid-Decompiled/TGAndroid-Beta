package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
public final class os9 extends qr9 implements Drawable.Callback {
    public final lic Z;
    public final int a0;
    public final int b0;
    public final int c0;
    public final int d0;
    public psf e0;
    public Bitmap f0;

    public os9(us9 us9Var, Rect rect, int i, int i2, int i3) {
        super(us9Var, rect, i);
        this.c0 = i2;
        this.d0 = i3;
        lic licVar = new lic();
        this.Z = licVar;
        licVar.setCallback(this);
        licVar.n = jh6.M0(2131743405, null);
        licVar.o = jh6.M0(2131743406, null);
        licVar.p = jh6.M0(2131743400, null);
        licVar.j = new b59(us9Var, (byte) 25);
        int i4 = this.c;
        this.a0 = i4;
        this.b0 = licVar.a(i4);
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

    public final float j0(ae2 ae2Var) {
        int i;
        if (ae2Var != null) {
            us9 us9Var = this.a;
            if (us9Var.s || us9Var.u) {
                i = am.X1(Math.max(0.0f, Math.min(1.0f, ae2Var.L1)), this.S, this.Q);
                return i;
            }
        }
        i = this.Q;
        return i;
    }

    public final float k0(ae2 ae2Var) {
        if (ae2Var != null) {
            us9 us9Var = this.a;
            if (us9Var.s || us9Var.u) {
                return am.U1(this.R, this.P, Math.max(0.0f, Math.min(1.0f, ae2Var.L1)));
            }
        }
        return this.P;
    }

    @Override
    public final void r(Canvas canvas) {
        Rect rect = this.b;
        int i = rect.left;
        int i2 = rect.top;
        lic licVar = this.Z;
        licVar.setBounds(i, i2, this.a0 + i, this.b0 + i2);
        licVar.draw(canvas);
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
