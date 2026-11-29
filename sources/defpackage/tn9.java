package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
public final class tn9 extends vm9 implements Drawable.Callback {
    public final hdc X;
    public final int Y;
    public final int Z;
    public final int a0;
    public final int b0;
    public bnf c0;
    public Bitmap d0;

    public tn9(zn9 zn9Var, Rect rect, int i, int i2, int i3) {
        super(zn9Var, rect, i);
        this.a0 = i2;
        this.b0 = i3;
        hdc hdcVar = new hdc();
        this.X = hdcVar;
        hdcVar.setCallback(this);
        hdcVar.n = nd6.M0(2131743454, null);
        hdcVar.o = nd6.M0(2131743455, null);
        hdcVar.p = nd6.M0(2131743449, null);
        hdcVar.j = new j89(zn9Var, (byte) 14);
        int i4 = this.c;
        this.Y = i4;
        this.Z = hdcVar.a(i4);
    }

    @Override
    public final int H() {
        Rect rect = this.b;
        return rect.top + this.Z + rect.bottom;
    }

    @Override
    public final boolean X(MotionEvent motionEvent) {
        View view = this.W;
        if (view != null) {
            return this.X.i.a(view, motionEvent);
        }
        return false;
    }

    public final float h0(id2 id2Var) {
        int i;
        if (id2Var != null) {
            zn9 zn9Var = this.a;
            if (zn9Var.s || zn9Var.u) {
                i = hm.U1(Math.max(0.0f, Math.min(1.0f, id2Var.L1)), this.Q, this.O);
                return i;
            }
        }
        i = this.O;
        return i;
    }

    public final float i0(id2 id2Var) {
        if (id2Var != null) {
            zn9 zn9Var = this.a;
            if (zn9Var.s || zn9Var.u) {
                return hm.R1(this.P, this.N, Math.max(0.0f, Math.min(1.0f, id2Var.L1)));
            }
        }
        return this.N;
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        View view = this.W;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override
    public final void p(Canvas canvas) {
        Rect rect = this.b;
        int i = rect.left;
        int i2 = rect.top;
        hdc hdcVar = this.X;
        hdcVar.setBounds(i, i2, this.Y + i, this.Z + i2);
        hdcVar.draw(canvas);
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
