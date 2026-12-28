package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
public final class e87 extends kf9 {
    public boolean i3;
    public boolean j3;
    public int k3;
    public int l3;
    public final f87 m3;

    public e87(f87 f87Var, Context context, wie wieVar) {
        super(context, wieVar);
        this.m3 = f87Var;
        setOnScrollListener(new eq2(this, (byte) 28));
        i(new ws(this, (byte) 9));
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        f87 f87Var = this.m3;
        x77 x77Var = f87Var.f;
        o38 o38Var = f87Var.e;
        boolean z2 = f87Var.c.t;
        boolean z3 = this.j3;
        if (!z2 ? z3 || o38Var == null || o38Var.e == null || !o38Var.f || motionEvent.getY() >= o38Var.e.getBottom() : z3 || o38Var == null || o38Var.e == null || !o38Var.f || motionEvent.getY() <= o38Var.e.getTop()) {
            if (!this.i3 && my2.e().h(motionEvent, f87Var.b, null, this.r2)) {
                z = true;
            } else {
                z = false;
            }
            if (((x77Var.N() && motionEvent.getAction() == 0) || motionEvent.getAction() == 2) && x77Var.N()) {
                if (x77Var.r0 == null) {
                    s34 s34Var = new s34(x77Var, x77Var.f, x77Var.n, x77Var.r, (byte) 1);
                    x77Var.r0 = s34Var;
                    s34Var.a();
                }
                x77Var.r0.b();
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
        f87 f87Var = this.m3;
        boolean g = f87Var.g();
        tb6 currentLayoutManager = f87Var.getCurrentLayoutManager();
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
                i6 = this.l3 - i8;
            }
            i5 = top - i6;
        } else {
            i5 = 0;
        }
        super.onLayout(z, i, i2, i3, i4);
        if (f87Var.M) {
            f87Var.L = true;
            currentLayoutManager.g1(0, 100000);
            super.onLayout(false, i, i2, i3, i4);
            f87Var.L = false;
            f87Var.M = false;
        } else if (M0 != -1 && i7 == this.k3 && i8 - this.l3 != 0) {
            f87Var.L = true;
            currentLayoutManager.h1(M0, i5, false);
            super.onLayout(false, i, i2, i3, i4);
            f87Var.L = false;
        }
        this.l3 = i8;
        this.k3 = i7;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        f87 f87Var = this.m3;
        o38 o38Var = f87Var.e;
        if (o38Var != null) {
            o38Var.d = Integer.valueOf(size);
            ub ubVar = o38Var.e;
            if (ubVar != null) {
                ubVar.requestLayout();
            }
        }
        float min = (int) Math.min(nm.M(126.0f), nm.q.y * 0.22f);
        f87Var.w = min;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size + ((int) min), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        f87 f87Var = this.m3;
        o38 o38Var = f87Var.e;
        boolean z = f87Var.c.t;
        boolean z2 = this.j3;
        if (z) {
            if (!z2 && o38Var != null && o38Var.e != null && o38Var.f && motionEvent.getY() > o38Var.e.getTop()) {
                return false;
            }
        } else if (!z2 && o38Var != null && o38Var.e != null && o38Var.f && motionEvent.getY() < o38Var.e.getBottom()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void q0(int i) {
        f87 f87Var = this.m3;
        f87Var.invalidate();
        f87Var.b();
    }

    @Override
    public final void requestLayout() {
        if (this.m3.L) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        f87 f87Var = this.m3;
        f87Var.invalidate();
        f87Var.b();
    }
}
