package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
public final class f87 extends dg9 {
    public boolean g3;
    public boolean h3;
    public int i3;
    public int j3;
    public final g87 k3;

    public f87(g87 g87Var, Context context, yxb yxbVar) {
        super(context, yxbVar);
        this.k3 = g87Var;
        setOnScrollListener(new br2(this, (byte) 26));
        i(new e87(this));
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        g87 g87Var = this.k3;
        w77 w77Var = g87Var.f;
        f38 f38Var = g87Var.e;
        boolean z2 = g87Var.c.t;
        boolean z3 = this.h3;
        if (!z2 ? z3 || f38Var == null || f38Var.e == null || !f38Var.f || motionEvent.getY() >= f38Var.e.getBottom() : z3 || f38Var == null || f38Var.e == null || !f38Var.f || motionEvent.getY() <= f38Var.e.getTop()) {
            if (!this.g3 && iz2.e().h(motionEvent, g87Var.b, null, this.o2)) {
                z = true;
            } else {
                z = false;
            }
            if (((w77Var.N() && motionEvent.getAction() == 0) || motionEvent.getAction() == 2) && w77Var.N()) {
                if (w77Var.o0 == null) {
                    h34 h34Var = new h34(w77Var, w77Var.f, w77Var.n, w77Var.r, (byte) 1);
                    w77Var.o0 = h34Var;
                    h34Var.a();
                }
                w77Var.o0.b();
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
        g87 g87Var = this.k3;
        boolean g = g87Var.g();
        nb6 currentLayoutManager = g87Var.getCurrentLayoutManager();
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
                i6 = this.j3 - i8;
            }
            i5 = top - i6;
        } else {
            i5 = 0;
        }
        super.onLayout(z, i, i2, i3, i4);
        if (g87Var.J) {
            g87Var.I = true;
            currentLayoutManager.g1(0, 100000);
            super.onLayout(false, i, i2, i3, i4);
            g87Var.I = false;
            g87Var.J = false;
        } else if (M0 != -1 && i7 == this.i3 && i8 - this.j3 != 0) {
            g87Var.I = true;
            currentLayoutManager.h1(M0, i5, false);
            super.onLayout(false, i, i2, i3, i4);
            g87Var.I = false;
        }
        this.j3 = i8;
        this.i3 = i7;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        g87 g87Var = this.k3;
        f38 f38Var = g87Var.e;
        if (f38Var != null) {
            f38Var.d = Integer.valueOf(size);
            wb wbVar = f38Var.e;
            if (wbVar != null) {
                wbVar.requestLayout();
            }
        }
        float min = (int) Math.min(bm.M(126.0f), bm.q.y * 0.22f);
        g87Var.w = min;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size + ((int) min), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        g87 g87Var = this.k3;
        f38 f38Var = g87Var.e;
        boolean z = g87Var.c.t;
        boolean z2 = this.h3;
        if (z) {
            if (!z2 && f38Var != null && f38Var.e != null && f38Var.f && motionEvent.getY() > f38Var.e.getTop()) {
                return false;
            }
        } else if (!z2 && f38Var != null && f38Var.e != null && f38Var.f && motionEvent.getY() < f38Var.e.getBottom()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void p0(int i) {
        g87 g87Var = this.k3;
        g87Var.invalidate();
        g87Var.b();
    }

    @Override
    public final void requestLayout() {
        if (this.k3.I) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        g87 g87Var = this.k3;
        g87Var.invalidate();
        g87Var.b();
    }
}
