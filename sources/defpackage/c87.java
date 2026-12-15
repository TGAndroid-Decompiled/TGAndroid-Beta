package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
public final class c87 extends ag9 {
    public boolean g3;
    public boolean h3;
    public int i3;
    public int j3;
    public final d87 k3;

    public c87(d87 d87Var, Context context, rxb rxbVar) {
        super(context, rxbVar);
        this.k3 = d87Var;
        setOnScrollListener(new br2(this, (byte) 26));
        i(new b87(this));
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        d87 d87Var = this.k3;
        t77 t77Var = d87Var.f;
        b38 b38Var = d87Var.e;
        boolean z2 = d87Var.c.t;
        boolean z3 = this.h3;
        if (!z2 ? z3 || b38Var == null || b38Var.e == null || !b38Var.f || motionEvent.getY() >= b38Var.e.getBottom() : z3 || b38Var == null || b38Var.e == null || !b38Var.f || motionEvent.getY() <= b38Var.e.getTop()) {
            if (!this.g3 && iz2.e().h(motionEvent, d87Var.b, null, this.o2)) {
                z = true;
            } else {
                z = false;
            }
            if (((t77Var.N() && motionEvent.getAction() == 0) || motionEvent.getAction() == 2) && t77Var.N()) {
                if (t77Var.o0 == null) {
                    f34 f34Var = new f34(t77Var, t77Var.f, t77Var.n, t77Var.r, (byte) 1);
                    t77Var.o0 = f34Var;
                    f34Var.a();
                }
                t77Var.o0.b();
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
        d87 d87Var = this.k3;
        boolean g = d87Var.g();
        lb6 currentLayoutManager = d87Var.getCurrentLayoutManager();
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
        if (d87Var.J) {
            d87Var.I = true;
            currentLayoutManager.g1(0, 100000);
            super.onLayout(false, i, i2, i3, i4);
            d87Var.I = false;
            d87Var.J = false;
        } else if (M0 != -1 && i7 == this.i3 && i8 - this.j3 != 0) {
            d87Var.I = true;
            currentLayoutManager.h1(M0, i5, false);
            super.onLayout(false, i, i2, i3, i4);
            d87Var.I = false;
        }
        this.j3 = i8;
        this.i3 = i7;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        d87 d87Var = this.k3;
        b38 b38Var = d87Var.e;
        if (b38Var != null) {
            b38Var.d = Integer.valueOf(size);
            wb wbVar = b38Var.e;
            if (wbVar != null) {
                wbVar.requestLayout();
            }
        }
        float min = (int) Math.min(bm.M(126.0f), bm.q.y * 0.22f);
        d87Var.w = min;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size + ((int) min), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        d87 d87Var = this.k3;
        b38 b38Var = d87Var.e;
        boolean z = d87Var.c.t;
        boolean z2 = this.h3;
        if (z) {
            if (!z2 && b38Var != null && b38Var.e != null && b38Var.f && motionEvent.getY() > b38Var.e.getTop()) {
                return false;
            }
        } else if (!z2 && b38Var != null && b38Var.e != null && b38Var.f && motionEvent.getY() < b38Var.e.getBottom()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void p0(int i) {
        d87 d87Var = this.k3;
        d87Var.invalidate();
        d87Var.b();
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
        d87 d87Var = this.k3;
        d87Var.invalidate();
        d87Var.b();
    }
}
