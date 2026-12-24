package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
public final class uv9 extends wu9 implements Drawable.Callback {
    public final hnc Z;
    public final int a0;
    public final int b0;
    public final int c0;
    public final int d0;
    public eyf e0;
    public Bitmap f0;

    public uv9(aw9 aw9Var, Rect rect, int i, int i2, int i3) {
        super(aw9Var, rect, i);
        this.c0 = i2;
        this.d0 = i3;
        hnc hncVar = new hnc();
        this.Z = hncVar;
        hncVar.setCallback(this);
        hncVar.n = wi6.M0(2131743308, null);
        hncVar.o = wi6.M0(2131743309, null);
        hncVar.p = wi6.M0(2131743303, null);
        hncVar.j = new j69(aw9Var, (byte) 28);
        int i4 = this.c;
        this.a0 = i4;
        this.b0 = hncVar.a(i4);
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

    public final float j0(fe2 fe2Var) {
        int i;
        if (fe2Var != null) {
            aw9 aw9Var = this.a;
            if (aw9Var.s || aw9Var.u) {
                i = bm.Y1(Math.max(0.0f, Math.min(1.0f, fe2Var.L1)), this.S, this.Q);
                return i;
            }
        }
        i = this.Q;
        return i;
    }

    public final float k0(fe2 fe2Var) {
        if (fe2Var != null) {
            aw9 aw9Var = this.a;
            if (aw9Var.s || aw9Var.u) {
                return bm.V1(this.R, this.P, Math.max(0.0f, Math.min(1.0f, fe2Var.L1)));
            }
        }
        return this.P;
    }

    @Override
    public final void r(Canvas canvas) {
        Rect rect = this.b;
        int i = rect.left;
        int i2 = rect.top;
        hnc hncVar = this.Z;
        hncVar.setBounds(i, i2, this.a0 + i, this.b0 + i2);
        hncVar.draw(canvas);
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
