package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
public final class g47 extends ra9 {
    public boolean f3;
    public boolean g3;
    public int h3;
    public int i3;
    public final h47 j3;

    public g47(h47 h47Var, Context context, trb trbVar) {
        super(context, trbVar);
        this.j3 = h47Var;
        setOnScrollListener(new dp2(this, (byte) 24));
        i(new f47(this));
    }

    @Override
    public final void o0(int i) {
        h47 h47Var = this.j3;
        h47Var.invalidate();
        h47Var.b();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        h47 h47Var = this.j3;
        x37 x37Var = h47Var.f;
        xx7 xx7Var = h47Var.e;
        boolean z2 = h47Var.c.t;
        boolean z3 = this.g3;
        if (!z2 ? z3 || xx7Var == null || xx7Var.e == null || !xx7Var.f || motionEvent.getY() >= xx7Var.e.getBottom() : z3 || xx7Var == null || xx7Var.e == null || !xx7Var.f || motionEvent.getY() <= xx7Var.e.getTop()) {
            if (!this.f3 && cx2.e().h(motionEvent, h47Var.b, null, this.o2)) {
                z = true;
            } else {
                z = false;
            }
            if (((x37Var.N() && motionEvent.getAction() == 0) || motionEvent.getAction() == 2) && x37Var.N()) {
                if (x37Var.o0 == null) {
                    t04 t04Var = new t04(x37Var, x37Var.f, x37Var.n, x37Var.r, (byte) 1);
                    x37Var.o0 = t04Var;
                    t04Var.a();
                }
                x37Var.o0.b();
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
        h47 h47Var = this.j3;
        boolean g = h47Var.g();
        e76 currentLayoutManager = h47Var.getCurrentLayoutManager();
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
        if (h47Var.J) {
            h47Var.I = true;
            currentLayoutManager.g1(0, 100000);
            super.onLayout(false, i, i2, i3, i4);
            h47Var.I = false;
            h47Var.J = false;
        } else if (M0 != -1 && i7 == this.h3 && i8 - this.i3 != 0) {
            h47Var.I = true;
            currentLayoutManager.h1(M0, i5, false);
            super.onLayout(false, i, i2, i3, i4);
            h47Var.I = false;
        }
        this.i3 = i8;
        this.h3 = i7;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        h47 h47Var = this.j3;
        xx7 xx7Var = h47Var.e;
        if (xx7Var != null) {
            xx7Var.d = Integer.valueOf(size);
            tb tbVar = xx7Var.e;
            if (tbVar != null) {
                tbVar.requestLayout();
            }
        }
        float min = (int) Math.min(hl.M(126.0f), hl.q.y * 0.22f);
        h47Var.w = min;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size + ((int) min), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        h47 h47Var = this.j3;
        xx7 xx7Var = h47Var.e;
        boolean z = h47Var.c.t;
        boolean z2 = this.g3;
        if (z) {
            if (!z2 && xx7Var != null && xx7Var.e != null && xx7Var.f && motionEvent.getY() > xx7Var.e.getTop()) {
                return false;
            }
        } else if (!z2 && xx7Var != null && xx7Var.e != null && xx7Var.f && motionEvent.getY() < xx7Var.e.getBottom()) {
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
        h47 h47Var = this.j3;
        h47Var.invalidate();
        h47Var.b();
    }
}
