package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
public final class f57 extends tb9 {
    public boolean f3;
    public boolean g3;
    public int h3;
    public int i3;
    public final g57 j3;

    public f57(g57 g57Var, Context context, ysb ysbVar) {
        super(context, ysbVar);
        this.j3 = g57Var;
        setOnScrollListener(new tp2(this, (byte) 25));
        i(new e57(this));
    }

    @Override
    public final void o0(int i) {
        g57 g57Var = this.j3;
        g57Var.invalidate();
        g57Var.b();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        g57 g57Var = this.j3;
        w47 w47Var = g57Var.f;
        bz7 bz7Var = g57Var.e;
        boolean z2 = g57Var.c.t;
        boolean z3 = this.g3;
        if (!z2 ? z3 || bz7Var == null || bz7Var.e == null || !bz7Var.f || motionEvent.getY() >= bz7Var.e.getBottom() : z3 || bz7Var == null || bz7Var.e == null || !bz7Var.f || motionEvent.getY() <= bz7Var.e.getTop()) {
            if (!this.f3 && vx2.e().h(motionEvent, g57Var.b, null, this.o2)) {
                z = true;
            } else {
                z = false;
            }
            if (((w47Var.N() && motionEvent.getAction() == 0) || motionEvent.getAction() == 2) && w47Var.N()) {
                if (w47Var.o0 == null) {
                    q14 q14Var = new q14(w47Var, w47Var.f, w47Var.n, w47Var.r, (byte) 1);
                    w47Var.o0 = q14Var;
                    q14Var.a();
                }
                w47Var.o0.b();
            }
            if (super.onInterceptTouchEvent(motionEvent) || z) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M0;
        int i5;
        int i6;
        int i7 = i3 - i;
        int i8 = i4 - i2;
        g57 g57Var = this.j3;
        boolean g = g57Var.g();
        b86 currentLayoutManager = g57Var.getCurrentLayoutManager();
        if (g) {
            M0 = currentLayoutManager.K0();
        } else {
            M0 = currentLayoutManager.M0();
        }
        View m = currentLayoutManager.m(M0);
        if (m != null) {
            int top = m.getTop();
            if (g) {
                i6 = 0;
            } else {
                i6 = this.i3 - i8;
            }
            i5 = top - i6;
        } else {
            i5 = 0;
        }
        super.onLayout(z, i, i2, i3, i4);
        if (g57Var.J) {
            g57Var.I = true;
            currentLayoutManager.g1(0, 100000);
            super.onLayout(false, i, i2, i3, i4);
            g57Var.I = false;
            g57Var.J = false;
        } else if (M0 != -1 && i7 == this.h3 && i8 - this.i3 != 0) {
            g57Var.I = true;
            currentLayoutManager.h1(M0, i5, false);
            super.onLayout(false, i, i2, i3, i4);
            g57Var.I = false;
        }
        this.i3 = i8;
        this.h3 = i7;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        g57 g57Var = this.j3;
        bz7 bz7Var = g57Var.e;
        if (bz7Var != null) {
            bz7Var.d = Integer.valueOf(size);
            sb sbVar = bz7Var.e;
            if (sbVar != null) {
                sbVar.requestLayout();
            }
        }
        float min = (int) Math.min(gl.M(126.0f), gl.q.y * 0.22f);
        g57Var.w = min;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size + ((int) min), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        g57 g57Var = this.j3;
        bz7 bz7Var = g57Var.e;
        boolean z = g57Var.c.t;
        boolean z2 = this.g3;
        if (z) {
            if (!z2 && bz7Var != null && bz7Var.e != null && bz7Var.f && motionEvent.getY() > bz7Var.e.getTop()) {
                return false;
            }
        } else if (!z2 && bz7Var != null && bz7Var.e != null && bz7Var.f && motionEvent.getY() < bz7Var.e.getBottom()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void requestLayout() {
        if (this.j3.I) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        g57 g57Var = this.j3;
        g57Var.invalidate();
        g57Var.b();
    }
}
