package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
public final class jn9 extends lm9 implements Drawable.Callback {
    public final wcc X;
    public final int Y;
    public final int Z;
    public final int a0;
    public final int b0;
    public pmf c0;
    public Bitmap d0;

    public jn9(pn9 pn9Var, Rect rect, int i, int i2, int i3) {
        super(pn9Var, rect, i);
        this.a0 = i2;
        this.b0 = i3;
        wcc wccVar = new wcc();
        this.X = wccVar;
        wccVar.setCallback(this);
        wccVar.n = sc6.M0(2131743478, null);
        wccVar.o = sc6.M0(2131743479, null);
        wccVar.p = sc6.M0(2131743473, null);
        wccVar.j = new d89(pn9Var, (byte) 13);
        int i4 = this.c;
        this.Y = i4;
        this.Z = wccVar.a(i4);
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

    public final float h0(lc2 lc2Var) {
        int i;
        if (lc2Var != null) {
            pn9 pn9Var = this.a;
            if (pn9Var.s || pn9Var.u) {
                i = gl.V1(Math.max(0.0f, Math.min(1.0f, lc2Var.L1)), this.Q, this.O);
                return i;
            }
        }
        i = this.O;
        return i;
    }

    public final float i0(lc2 lc2Var) {
        if (lc2Var != null) {
            pn9 pn9Var = this.a;
            if (pn9Var.s || pn9Var.u) {
                return gl.S1(this.P, this.N, Math.max(0.0f, Math.min(1.0f, lc2Var.L1)));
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
        wcc wccVar = this.X;
        wccVar.setBounds(i, i2, this.Y + i, this.Z + i2);
        wccVar.draw(canvas);
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
