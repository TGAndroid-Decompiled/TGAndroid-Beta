package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
public final class e57 extends ub9 {
    public boolean f3;
    public boolean g3;
    public int h3;
    public int i3;
    public final f57 j3;

    public e57(f57 f57Var, Context context, atb atbVar) {
        super(context, atbVar);
        this.j3 = f57Var;
        setOnScrollListener(new tp2(this, (byte) 25));
        i(new d57(this));
    }

    @Override
    public final void o0(int i) {
        f57 f57Var = this.j3;
        f57Var.invalidate();
        f57Var.b();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        f57 f57Var = this.j3;
        v47 v47Var = f57Var.f;
        cz7 cz7Var = f57Var.e;
        boolean z2 = f57Var.c.t;
        boolean z3 = this.g3;
        if (!z2 ? z3 || cz7Var == null || cz7Var.e == null || !cz7Var.f || motionEvent.getY() >= cz7Var.e.getBottom() : z3 || cz7Var == null || cz7Var.e == null || !cz7Var.f || motionEvent.getY() <= cz7Var.e.getTop()) {
            if (!this.f3 && vx2.e().h(motionEvent, f57Var.b, null, this.o2)) {
                z = true;
            } else {
                z = false;
            }
            if (((v47Var.N() && motionEvent.getAction() == 0) || motionEvent.getAction() == 2) && v47Var.N()) {
                if (v47Var.o0 == null) {
                    p14 p14Var = new p14(v47Var, v47Var.f, v47Var.n, v47Var.r, (byte) 1);
                    v47Var.o0 = p14Var;
                    p14Var.a();
                }
                v47Var.o0.b();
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
        f57 f57Var = this.j3;
        boolean g = f57Var.g();
        a86 currentLayoutManager = f57Var.getCurrentLayoutManager();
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
        if (f57Var.J) {
            f57Var.I = true;
            currentLayoutManager.g1(0, 100000);
            super.onLayout(false, i, i2, i3, i4);
            f57Var.I = false;
            f57Var.J = false;
        } else if (M0 != -1 && i7 == this.h3 && i8 - this.i3 != 0) {
            f57Var.I = true;
            currentLayoutManager.h1(M0, i5, false);
            super.onLayout(false, i, i2, i3, i4);
            f57Var.I = false;
        }
        this.i3 = i8;
        this.h3 = i7;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        f57 f57Var = this.j3;
        cz7 cz7Var = f57Var.e;
        if (cz7Var != null) {
            cz7Var.d = Integer.valueOf(size);
            sb sbVar = cz7Var.e;
            if (sbVar != null) {
                sbVar.requestLayout();
            }
        }
        float min = (int) Math.min(gl.M(126.0f), gl.q.y * 0.22f);
        f57Var.w = min;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size + ((int) min), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        f57 f57Var = this.j3;
        cz7 cz7Var = f57Var.e;
        boolean z = f57Var.c.t;
        boolean z2 = this.g3;
        if (z) {
            if (!z2 && cz7Var != null && cz7Var.e != null && cz7Var.f && motionEvent.getY() > cz7Var.e.getTop()) {
                return false;
            }
        } else if (!z2 && cz7Var != null && cz7Var.e != null && cz7Var.f && motionEvent.getY() < cz7Var.e.getBottom()) {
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
        f57 f57Var = this.j3;
        f57Var.invalidate();
        f57Var.b();
    }
}
