package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
public final class i87 extends gg9 {
    public boolean g3;
    public boolean h3;
    public int i3;
    public int j3;
    public final j87 k3;

    public i87(j87 j87Var, Context context, cyb cybVar) {
        super(context, cybVar);
        this.k3 = j87Var;
        setOnScrollListener(new br2(this, (byte) 26));
        i(new h87(this));
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        j87 j87Var = this.k3;
        z77 z77Var = j87Var.f;
        j38 j38Var = j87Var.e;
        boolean z2 = j87Var.c.t;
        boolean z3 = this.h3;
        if (!z2 ? z3 || j38Var == null || j38Var.e == null || !j38Var.f || motionEvent.getY() >= j38Var.e.getBottom() : z3 || j38Var == null || j38Var.e == null || !j38Var.f || motionEvent.getY() <= j38Var.e.getTop()) {
            if (!this.g3 && iz2.e().h(motionEvent, j87Var.b, null, this.o2)) {
                z = true;
            } else {
                z = false;
            }
            if (((z77Var.N() && motionEvent.getAction() == 0) || motionEvent.getAction() == 2) && z77Var.N()) {
                if (z77Var.o0 == null) {
                    i34 i34Var = new i34(z77Var, z77Var.f, z77Var.n, z77Var.r, (byte) 1);
                    z77Var.o0 = i34Var;
                    i34Var.a();
                }
                z77Var.o0.b();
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
        j87 j87Var = this.k3;
        boolean g = j87Var.g();
        qb6 currentLayoutManager = j87Var.getCurrentLayoutManager();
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
        if (j87Var.J) {
            j87Var.I = true;
            currentLayoutManager.g1(0, 100000);
            super.onLayout(false, i, i2, i3, i4);
            j87Var.I = false;
            j87Var.J = false;
        } else if (M0 != -1 && i7 == this.i3 && i8 - this.j3 != 0) {
            j87Var.I = true;
            currentLayoutManager.h1(M0, i5, false);
            super.onLayout(false, i, i2, i3, i4);
            j87Var.I = false;
        }
        this.j3 = i8;
        this.i3 = i7;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        j87 j87Var = this.k3;
        j38 j38Var = j87Var.e;
        if (j38Var != null) {
            j38Var.d = Integer.valueOf(size);
            wb wbVar = j38Var.e;
            if (wbVar != null) {
                wbVar.requestLayout();
            }
        }
        float min = (int) Math.min(bm.M(126.0f), bm.q.y * 0.22f);
        j87Var.w = min;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size + ((int) min), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        j87 j87Var = this.k3;
        j38 j38Var = j87Var.e;
        boolean z = j87Var.c.t;
        boolean z2 = this.h3;
        if (z) {
            if (!z2 && j38Var != null && j38Var.e != null && j38Var.f && motionEvent.getY() > j38Var.e.getTop()) {
                return false;
            }
        } else if (!z2 && j38Var != null && j38Var.e != null && j38Var.f && motionEvent.getY() < j38Var.e.getBottom()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void p0(int i) {
        j87 j87Var = this.k3;
        j87Var.invalidate();
        j87Var.b();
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
        j87 j87Var = this.k3;
        j87Var.invalidate();
        j87Var.b();
    }
}
