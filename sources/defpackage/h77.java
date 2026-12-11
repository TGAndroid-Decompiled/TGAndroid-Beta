package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
public final class h77 extends ye9 {
    public boolean g3;
    public boolean h3;
    public int i3;
    public int j3;
    public final i77 k3;

    public h77(i77 i77Var, Context context, ewb ewbVar) {
        super(context, ewbVar);
        this.k3 = i77Var;
        setOnScrollListener(new pq2(this, (byte) 26));
        i(new g77(this));
    }

    @Override
    public final void o0(int i) {
        i77 i77Var = this.k3;
        i77Var.invalidate();
        i77Var.b();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        i77 i77Var = this.k3;
        y67 y67Var = i77Var.f;
        a28 a28Var = i77Var.e;
        boolean z2 = i77Var.c.t;
        boolean z3 = this.h3;
        if (!z2 ? z3 || a28Var == null || a28Var.e == null || !a28Var.f || motionEvent.getY() >= a28Var.e.getBottom() : z3 || a28Var == null || a28Var.e == null || !a28Var.f || motionEvent.getY() <= a28Var.e.getTop()) {
            if (!this.g3 && vy2.e().h(motionEvent, i77Var.b, null, this.o2)) {
                z = true;
            } else {
                z = false;
            }
            if (((y67Var.N() && motionEvent.getAction() == 0) || motionEvent.getAction() == 2) && y67Var.N()) {
                if (y67Var.o0 == null) {
                    r24 r24Var = new r24(y67Var, y67Var.f, y67Var.n, y67Var.r, (byte) 1);
                    y67Var.o0 = r24Var;
                    r24Var.a();
                }
                y67Var.o0.b();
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
        i77 i77Var = this.k3;
        boolean g = i77Var.g();
        pa6 currentLayoutManager = i77Var.getCurrentLayoutManager();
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
        if (i77Var.J) {
            i77Var.I = true;
            currentLayoutManager.g1(0, 100000);
            super.onLayout(false, i, i2, i3, i4);
            i77Var.I = false;
            i77Var.J = false;
        } else if (M0 != -1 && i7 == this.i3 && i8 - this.j3 != 0) {
            i77Var.I = true;
            currentLayoutManager.h1(M0, i5, false);
            super.onLayout(false, i, i2, i3, i4);
            i77Var.I = false;
        }
        this.j3 = i8;
        this.i3 = i7;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        i77 i77Var = this.k3;
        a28 a28Var = i77Var.e;
        if (a28Var != null) {
            a28Var.d = Integer.valueOf(size);
            vb vbVar = a28Var.e;
            if (vbVar != null) {
                vbVar.requestLayout();
            }
        }
        float min = (int) Math.min(am.M(126.0f), am.q.y * 0.22f);
        i77Var.w = min;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size + ((int) min), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        i77 i77Var = this.k3;
        a28 a28Var = i77Var.e;
        boolean z = i77Var.c.t;
        boolean z2 = this.h3;
        if (z) {
            if (!z2 && a28Var != null && a28Var.e != null && a28Var.f && motionEvent.getY() > a28Var.e.getTop()) {
                return false;
            }
        } else if (!z2 && a28Var != null && a28Var.e != null && a28Var.f && motionEvent.getY() < a28Var.e.getBottom()) {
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
        i77 i77Var = this.k3;
        i77Var.invalidate();
        i77Var.b();
    }
}
