package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
public final class qo9 extends sn9 implements Drawable.Callback {
    public final dec Z;
    public final int a0;
    public final int b0;
    public final int c0;
    public final int d0;
    public hof e0;
    public Bitmap f0;

    public qo9(wo9 wo9Var, Rect rect, int i, int i2, int i3) {
        super(wo9Var, rect, i);
        this.c0 = i2;
        this.d0 = i3;
        dec decVar = new dec();
        this.Z = decVar;
        decVar.setCallback(this);
        decVar.n = xd6.M0(2131743478, null);
        decVar.o = xd6.M0(2131743479, null);
        decVar.p = xd6.M0(2131743473, null);
        decVar.j = new j99(wo9Var, (byte) 13);
        int i4 = this.c;
        this.a0 = i4;
        this.b0 = decVar.a(i4);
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

    public final float j0(mc2 mc2Var) {
        int i;
        if (mc2Var != null) {
            wo9 wo9Var = this.a;
            if (wo9Var.s || wo9Var.u) {
                i = hl.V1(Math.max(0.0f, Math.min(1.0f, mc2Var.L1)), this.S, this.Q);
                return i;
            }
        }
        i = this.Q;
        return i;
    }

    public final float k0(mc2 mc2Var) {
        if (mc2Var != null) {
            wo9 wo9Var = this.a;
            if (wo9Var.s || wo9Var.u) {
                return hl.S1(this.R, this.P, Math.max(0.0f, Math.min(1.0f, mc2Var.L1)));
            }
        }
        return this.P;
    }

    @Override
    public final void r(Canvas canvas) {
        Rect rect = this.b;
        int i = rect.left;
        int i2 = rect.top;
        dec decVar = this.Z;
        decVar.setBounds(i, i2, this.a0 + i, this.b0 + i2);
        decVar.draw(canvas);
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
