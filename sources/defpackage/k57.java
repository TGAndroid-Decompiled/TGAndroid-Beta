package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
public final class k57 extends rb9 {
    public boolean i3;
    public boolean j3;
    public int k3;
    public int l3;
    public final l57 m3;

    public k57(l57 l57Var, Context context, wue wueVar) {
        super(context, wueVar);
        this.m3 = l57Var;
        setOnScrollListener(new qo2(this, (byte) 29));
        i(new ys(this, (byte) 10));
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        l57 l57Var = this.m3;
        d57 d57Var = l57Var.f;
        x08 x08Var = l57Var.e;
        boolean z2 = l57Var.c.t;
        boolean z3 = this.j3;
        if (!z2 ? z3 || x08Var == null || x08Var.e == null || !x08Var.f || motionEvent.getY() >= x08Var.e.getBottom() : z3 || x08Var == null || x08Var.e == null || !x08Var.f || motionEvent.getY() <= x08Var.e.getTop()) {
            if (!this.i3 && zw2.e().h(motionEvent, l57Var.b, null, this.r2)) {
                z = true;
            } else {
                z = false;
            }
            if (((d57Var.N() && motionEvent.getAction() == 0) || motionEvent.getAction() == 2) && d57Var.N()) {
                if (d57Var.r0 == null) {
                    z14 z14Var = new z14(d57Var, d57Var.f, d57Var.n, d57Var.r, (byte) 1);
                    d57Var.r0 = z14Var;
                    z14Var.a();
                }
                d57Var.r0.b();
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
        l57 l57Var = this.m3;
        boolean g = l57Var.g();
        l86 currentLayoutManager = l57Var.getCurrentLayoutManager();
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
        if (l57Var.M) {
            l57Var.L = true;
            currentLayoutManager.g1(0, 100000);
            super.onLayout(false, i, i2, i3, i4);
            l57Var.L = false;
            l57Var.M = false;
        } else if (M0 != -1 && i7 == this.k3 && i8 - this.l3 != 0) {
            l57Var.L = true;
            currentLayoutManager.h1(M0, i5, false);
            super.onLayout(false, i, i2, i3, i4);
            l57Var.L = false;
        }
        this.l3 = i8;
        this.k3 = i7;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        l57 l57Var = this.m3;
        x08 x08Var = l57Var.e;
        if (x08Var != null) {
            x08Var.d = Integer.valueOf(size);
            wb wbVar = x08Var.e;
            if (wbVar != null) {
                wbVar.requestLayout();
            }
        }
        float min = (int) Math.min(pm.M(126.0f), pm.q.y * 0.22f);
        l57Var.w = min;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size + ((int) min), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        l57 l57Var = this.m3;
        x08 x08Var = l57Var.e;
        boolean z = l57Var.c.t;
        boolean z2 = this.j3;
        if (z) {
            if (!z2 && x08Var != null && x08Var.e != null && x08Var.f && motionEvent.getY() > x08Var.e.getTop()) {
                return false;
            }
        } else if (!z2 && x08Var != null && x08Var.e != null && x08Var.f && motionEvent.getY() < x08Var.e.getBottom()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void q0(int i) {
        l57 l57Var = this.m3;
        l57Var.invalidate();
        l57Var.b();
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
        l57 l57Var = this.m3;
        l57Var.invalidate();
        l57Var.b();
    }
}
