package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
public final class j67 extends td9 {
    public boolean f3;
    public boolean g3;
    public int h3;
    public int i3;
    public final k67 j3;

    public j67(k67 k67Var, Context context, hvb hvbVar) {
        super(context, hvbVar);
        this.j3 = k67Var;
        setOnScrollListener(new hq2(this, (byte) 25));
        i(new i67(this));
    }

    @Override
    public final void o0(int i) {
        k67 k67Var = this.j3;
        k67Var.invalidate();
        k67Var.b();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        k67 k67Var = this.j3;
        a67 a67Var = k67Var.f;
        z08 z08Var = k67Var.e;
        boolean z2 = k67Var.c.t;
        boolean z3 = this.g3;
        if (!z2 ? z3 || z08Var == null || z08Var.e == null || !z08Var.f || motionEvent.getY() >= z08Var.e.getBottom() : z3 || z08Var == null || z08Var.e == null || !z08Var.f || motionEvent.getY() <= z08Var.e.getTop()) {
            if (!this.f3 && oy2.e().h(motionEvent, k67Var.b, null, this.o2)) {
                z = true;
            } else {
                z = false;
            }
            if (((a67Var.N() && motionEvent.getAction() == 0) || motionEvent.getAction() == 2) && a67Var.N()) {
                if (a67Var.o0 == null) {
                    l24 l24Var = new l24(a67Var, a67Var.f, a67Var.n, a67Var.r, (byte) 1);
                    a67Var.o0 = l24Var;
                    l24Var.a();
                }
                a67Var.o0.b();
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
        k67 k67Var = this.j3;
        boolean g = k67Var.g();
        g96 currentLayoutManager = k67Var.getCurrentLayoutManager();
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
        if (k67Var.J) {
            k67Var.I = true;
            currentLayoutManager.g1(0, 100000);
            super.onLayout(false, i, i2, i3, i4);
            k67Var.I = false;
            k67Var.J = false;
        } else if (M0 != -1 && i7 == this.h3 && i8 - this.i3 != 0) {
            k67Var.I = true;
            currentLayoutManager.h1(M0, i5, false);
            super.onLayout(false, i, i2, i3, i4);
            k67Var.I = false;
        }
        this.i3 = i8;
        this.h3 = i7;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        k67 k67Var = this.j3;
        z08 z08Var = k67Var.e;
        if (z08Var != null) {
            z08Var.d = Integer.valueOf(size);
            tb tbVar = z08Var.e;
            if (tbVar != null) {
                tbVar.requestLayout();
            }
        }
        float min = (int) Math.min(pl.M(126.0f), pl.q.y * 0.22f);
        k67Var.w = min;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size + ((int) min), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        k67 k67Var = this.j3;
        z08 z08Var = k67Var.e;
        boolean z = k67Var.c.t;
        boolean z2 = this.g3;
        if (z) {
            if (!z2 && z08Var != null && z08Var.e != null && z08Var.f && motionEvent.getY() > z08Var.e.getTop()) {
                return false;
            }
        } else if (!z2 && z08Var != null && z08Var.e != null && z08Var.f && motionEvent.getY() < z08Var.e.getBottom()) {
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
        k67 k67Var = this.j3;
        k67Var.invalidate();
        k67Var.b();
    }
}
