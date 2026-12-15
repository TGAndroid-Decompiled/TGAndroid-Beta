package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
public final class tt9 extends vs9 implements Drawable.Callback {
    public final ekc Z;
    public final int a0;
    public final int b0;
    public final int c0;
    public final int d0;
    public iuf e0;
    public Bitmap f0;

    public tt9(zt9 zt9Var, Rect rect, int i, int i2, int i3) {
        super(zt9Var, rect, i);
        this.c0 = i2;
        this.d0 = i3;
        ekc ekcVar = new ekc();
        this.Z = ekcVar;
        ekcVar.setCallback(this);
        ekcVar.n = fi6.M0(2131743389, null);
        ekcVar.o = fi6.M0(2131743390, null);
        ekcVar.p = fi6.M0(2131743384, null);
        ekcVar.j = new f49(zt9Var, (byte) 28);
        int i4 = this.c;
        this.a0 = i4;
        this.b0 = ekcVar.a(i4);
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
            zt9 zt9Var = this.a;
            if (zt9Var.s || zt9Var.u) {
                i = bm.X1(Math.max(0.0f, Math.min(1.0f, fe2Var.L1)), this.S, this.Q);
                return i;
            }
        }
        i = this.Q;
        return i;
    }

    public final float k0(fe2 fe2Var) {
        if (fe2Var != null) {
            zt9 zt9Var = this.a;
            if (zt9Var.s || zt9Var.u) {
                return bm.U1(this.R, this.P, Math.max(0.0f, Math.min(1.0f, fe2Var.L1)));
            }
        }
        return this.P;
    }

    @Override
    public final void r(Canvas canvas) {
        Rect rect = this.b;
        int i = rect.left;
        int i2 = rect.top;
        ekc ekcVar = this.Z;
        ekcVar.setBounds(i, i2, this.a0 + i, this.b0 + i2);
        ekcVar.draw(canvas);
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
