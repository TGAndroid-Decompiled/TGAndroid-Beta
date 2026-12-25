package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
public final class m1a extends o0a implements Drawable.Callback {
    public final guc c0;
    public final int d0;
    public final int e0;
    public final int f0;
    public final int g0;
    public h5g h0;
    public Bitmap i0;

    public m1a(s1a s1aVar, Rect rect, int i, int i2, int i3) {
        super(s1aVar, rect, i);
        this.f0 = i2;
        this.g0 = i3;
        guc gucVar = new guc();
        this.c0 = gucVar;
        gucVar.setCallback(this);
        gucVar.n = uo6.M0(2131743280, null);
        gucVar.o = uo6.M0(2131743281, null);
        gucVar.p = uo6.M0(2131743275, null);
        gucVar.j = new ov9(s1aVar, (byte) 7);
        int i4 = this.c;
        this.d0 = i4;
        this.e0 = gucVar.a(i4);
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

    public final float j0(kg2 kg2Var) {
        int i;
        if (kg2Var != null) {
            s1a s1aVar = this.a;
            if (s1aVar.s || s1aVar.u) {
                i = cn.Y1(Math.max(0.0f, Math.min(1.0f, kg2Var.N1)), this.V, this.T);
                return i;
            }
        }
        i = this.T;
        return i;
    }

    public final float k0(kg2 kg2Var) {
        if (kg2Var != null) {
            s1a s1aVar = this.a;
            if (s1aVar.s || s1aVar.u) {
                return cn.V1(this.U, this.S, Math.max(0.0f, Math.min(1.0f, kg2Var.N1)));
            }
        }
        return this.S;
    }

    @Override
    public final void r(Canvas canvas) {
        Rect rect = this.b;
        int i = rect.left;
        int i2 = rect.top;
        guc gucVar = this.c0;
        gucVar.setBounds(i, i2, this.d0 + i, this.e0 + i2);
        gucVar.draw(canvas);
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
