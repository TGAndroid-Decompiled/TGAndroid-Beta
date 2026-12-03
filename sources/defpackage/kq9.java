package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
public final class kq9 extends mp9 implements Drawable.Callback {
    public final egc Z;
    public final int a0;
    public final int b0;
    public final int c0;
    public final int d0;
    public jqf e0;
    public Bitmap f0;

    public kq9(qq9 qq9Var, Rect rect, int i, int i2, int i3) {
        super(qq9Var, rect, i);
        this.c0 = i2;
        this.d0 = i3;
        egc egcVar = new egc();
        this.Z = egcVar;
        egcVar.setCallback(this);
        egcVar.n = of6.M0(2131743472, null);
        egcVar.o = of6.M0(2131743473, null);
        egcVar.p = of6.M0(2131743467, null);
        egcVar.j = new ta9(qq9Var, (byte) 16);
        int i4 = this.c;
        this.a0 = i4;
        this.b0 = egcVar.a(i4);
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
            qq9 qq9Var = this.a;
            if (qq9Var.s || qq9Var.u) {
                i = ol.V1(Math.max(0.0f, Math.min(1.0f, sd2Var.L1)), this.S, this.Q);
                return i;
            }
        }
        i = this.Q;
        return i;
    }

    public final float k0(sd2 sd2Var) {
        if (sd2Var != null) {
            qq9 qq9Var = this.a;
            if (qq9Var.s || qq9Var.u) {
                return ol.S1(this.R, this.P, Math.max(0.0f, Math.min(1.0f, sd2Var.L1)));
            }
        }
        return this.P;
    }

    @Override
    public final void r(Canvas canvas) {
        Rect rect = this.b;
        int i = rect.left;
        int i2 = rect.top;
        egc egcVar = this.Z;
        egcVar.setBounds(i, i2, this.a0 + i, this.b0 + i2);
        egcVar.draw(canvas);
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
