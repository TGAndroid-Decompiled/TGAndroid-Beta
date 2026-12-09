package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
public final class t77 extends hf9 {
    public boolean g3;
    public boolean h3;
    public int i3;
    public int j3;
    public final u77 k3;

    public t77(u77 u77Var, Context context, iwb iwbVar) {
        super(context, iwbVar);
        this.k3 = u77Var;
        setOnScrollListener(new qq2(this, (byte) 26));
        i(new s77(this));
    }

    @Override
    public final void o0(int i) {
        u77 u77Var = this.k3;
        u77Var.invalidate();
        u77Var.b();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        u77 u77Var = this.k3;
        k77 k77Var = u77Var.f;
        l28 l28Var = u77Var.e;
        boolean z2 = u77Var.c.t;
        boolean z3 = this.h3;
        if (!z2 ? z3 || l28Var == null || l28Var.e == null || !l28Var.f || motionEvent.getY() >= l28Var.e.getBottom() : z3 || l28Var == null || l28Var.e == null || !l28Var.f || motionEvent.getY() <= l28Var.e.getTop()) {
            if (!this.g3 && yy2.e().h(motionEvent, u77Var.b, null, this.o2)) {
                z = true;
            } else {
                z = false;
            }
            if (((k77Var.N() && motionEvent.getAction() == 0) || motionEvent.getAction() == 2) && k77Var.N()) {
                if (k77Var.o0 == null) {
                    t24 t24Var = new t24(k77Var, k77Var.f, k77Var.n, k77Var.r, (byte) 1);
                    k77Var.o0 = t24Var;
                    t24Var.a();
                }
                k77Var.o0.b();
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
        u77 u77Var = this.k3;
        boolean g = u77Var.g();
        ra6 currentLayoutManager = u77Var.getCurrentLayoutManager();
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
        if (u77Var.J) {
            u77Var.I = true;
            currentLayoutManager.g1(0, 100000);
            super.onLayout(false, i, i2, i3, i4);
            u77Var.I = false;
            u77Var.J = false;
        } else if (M0 != -1 && i7 == this.i3 && i8 - this.j3 != 0) {
            u77Var.I = true;
            currentLayoutManager.h1(M0, i5, false);
            super.onLayout(false, i, i2, i3, i4);
            u77Var.I = false;
        }
        this.j3 = i8;
        this.i3 = i7;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        u77 u77Var = this.k3;
        l28 l28Var = u77Var.e;
        if (l28Var != null) {
            l28Var.d = Integer.valueOf(size);
            wb wbVar = l28Var.e;
            if (wbVar != null) {
                wbVar.requestLayout();
            }
        }
        float min = (int) Math.min(bm.M(126.0f), bm.q.y * 0.22f);
        u77Var.w = min;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size + ((int) min), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        u77 u77Var = this.k3;
        l28 l28Var = u77Var.e;
        boolean z = u77Var.c.t;
        boolean z2 = this.h3;
        if (z) {
            if (!z2 && l28Var != null && l28Var.e != null && l28Var.f && motionEvent.getY() > l28Var.e.getTop()) {
                return false;
            }
        } else if (!z2 && l28Var != null && l28Var.e != null && l28Var.f && motionEvent.getY() < l28Var.e.getBottom()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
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
        u77 u77Var = this.k3;
        u77Var.invalidate();
        u77Var.b();
    }
}
