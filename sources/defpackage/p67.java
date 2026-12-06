package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
public final class p67 extends ce9 {
    public boolean g3;
    public boolean h3;
    public int i3;
    public int j3;
    public final q67 k3;

    public p67(q67 q67Var, Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.k3 = q67Var;
        setOnScrollListener(new lq2(this, (byte) 25));
        i(new o67(this));
    }

    @Override
    public final void o0(int i) {
        q67 q67Var = this.k3;
        q67Var.invalidate();
        q67Var.b();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        q67 q67Var = this.k3;
        g67 g67Var = q67Var.f;
        g18 g18Var = q67Var.e;
        boolean z2 = q67Var.c.t;
        boolean z3 = this.h3;
        if (!z2 ? z3 || g18Var == null || g18Var.e == null || !g18Var.f || motionEvent.getY() >= g18Var.e.getBottom() : z3 || g18Var == null || g18Var.e == null || !g18Var.f || motionEvent.getY() <= g18Var.e.getTop()) {
            if (!this.g3 && ty2.e().h(motionEvent, q67Var.b, null, this.o2)) {
                z = true;
            } else {
                z = false;
            }
            if (((g67Var.N() && motionEvent.getAction() == 0) || motionEvent.getAction() == 2) && g67Var.N()) {
                if (g67Var.o0 == null) {
                    p24 p24Var = new p24(g67Var, g67Var.f, g67Var.n, g67Var.r, (byte) 1);
                    g67Var.o0 = p24Var;
                    p24Var.a();
                }
                g67Var.o0.b();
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
        q67 q67Var = this.k3;
        boolean g = q67Var.g();
        l96 currentLayoutManager = q67Var.getCurrentLayoutManager();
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
        if (q67Var.J) {
            q67Var.I = true;
            currentLayoutManager.g1(0, 100000);
            super.onLayout(false, i, i2, i3, i4);
            q67Var.I = false;
            q67Var.J = false;
        } else if (M0 != -1 && i7 == this.i3 && i8 - this.j3 != 0) {
            q67Var.I = true;
            currentLayoutManager.h1(M0, i5, false);
            super.onLayout(false, i, i2, i3, i4);
            q67Var.I = false;
        }
        this.j3 = i8;
        this.i3 = i7;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        q67 q67Var = this.k3;
        g18 g18Var = q67Var.e;
        if (g18Var != null) {
            g18Var.d = Integer.valueOf(size);
            vb vbVar = g18Var.e;
            if (vbVar != null) {
                vbVar.requestLayout();
            }
        }
        float min = (int) Math.min(ul.M(126.0f), ul.q.y * 0.22f);
        q67Var.w = min;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size + ((int) min), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        q67 q67Var = this.k3;
        g18 g18Var = q67Var.e;
        boolean z = q67Var.c.t;
        boolean z2 = this.h3;
        if (z) {
            if (!z2 && g18Var != null && g18Var.e != null && g18Var.f && motionEvent.getY() > g18Var.e.getTop()) {
                return false;
            }
        } else if (!z2 && g18Var != null && g18Var.e != null && g18Var.f && motionEvent.getY() < g18Var.e.getBottom()) {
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
        q67 q67Var = this.k3;
        q67Var.invalidate();
        q67Var.b();
    }
}
