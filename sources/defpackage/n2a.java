package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
public final class n2a extends p1a implements Drawable.Callback {
    public final pvc c0;
    public final int d0;
    public final int e0;
    public final int f0;
    public final int g0;
    public q6g h0;
    public Bitmap i0;

    public n2a(t2a t2aVar, Rect rect, int i, int i2, int i3) {
        super(t2aVar, rect, i);
        this.f0 = i2;
        this.g0 = i3;
        pvc pvcVar = new pvc();
        this.c0 = pvcVar;
        pvcVar.setCallback(this);
        pvcVar.n = xo6.M0(2131743277, null);
        pvcVar.o = xo6.M0(2131743278, null);
        pvcVar.p = xo6.M0(2131743272, null);
        pvcVar.j = new hy9(t2aVar, (byte) 5);
        int i4 = this.c;
        this.d0 = i4;
        this.e0 = pvcVar.a(i4);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.e0 + rect.bottom;
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        View view = this.b0;
        if (view != null) {
            return this.c0.i.a(view, motionEvent);
        }
        return false;
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        View view = this.b0;
        if (view != null) {
            view.invalidate();
        }
    }

    public final float j0(lg2 lg2Var) {
        int i;
        if (lg2Var != null) {
            t2a t2aVar = this.a;
            if (t2aVar.s || t2aVar.u) {
                i = cn.Y1(Math.max(0.0f, Math.min(1.0f, lg2Var.N1)), this.V, this.T);
                return i;
            }
        }
        i = this.T;
        return i;
    }

    public final float k0(lg2 lg2Var) {
        if (lg2Var != null) {
            t2a t2aVar = this.a;
            if (t2aVar.s || t2aVar.u) {
                return cn.V1(this.U, this.S, Math.max(0.0f, Math.min(1.0f, lg2Var.N1)));
            }
        }
        return this.S;
    }

    @Override
    public final void r(Canvas canvas) {
        Rect rect = this.b;
        int i = rect.left;
        int i2 = rect.top;
        pvc pvcVar = this.c0;
        pvcVar.setBounds(i, i2, this.d0 + i, this.e0 + i2);
        pvcVar.draw(canvas);
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
