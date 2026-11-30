package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
public final class e37 extends l99 {
    public boolean f3;
    public boolean g3;
    public int h3;
    public int i3;
    public final f37 j3;

    public e37(f37 f37Var, Context context, kqb kqbVar) {
        super(context, kqbVar);
        this.j3 = f37Var;
        setOnScrollListener(new cp2(this, (byte) 24));
        i(new d37(this));
    }

    @Override
    public final void o0(int i) {
        f37 f37Var = this.j3;
        f37Var.invalidate();
        f37Var.b();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        f37 f37Var = this.j3;
        v27 v27Var = f37Var.f;
        qw7 qw7Var = f37Var.e;
        boolean z2 = f37Var.c.t;
        boolean z3 = this.g3;
        if (!z2 ? z3 || qw7Var == null || qw7Var.e == null || !qw7Var.f || motionEvent.getY() >= qw7Var.e.getBottom() : z3 || qw7Var == null || qw7Var.e == null || !qw7Var.f || motionEvent.getY() <= qw7Var.e.getTop()) {
            if (!this.f3 && ax2.e().h(motionEvent, f37Var.b, null, this.o2)) {
                z = true;
            } else {
                z = false;
            }
            if (((v27Var.N() && motionEvent.getAction() == 0) || motionEvent.getAction() == 2) && v27Var.N()) {
                if (v27Var.o0 == null) {
                    q04 q04Var = new q04(v27Var, v27Var.f, v27Var.n, v27Var.r, (byte) 1);
                    v27Var.o0 = q04Var;
                    q04Var.a();
                }
                v27Var.o0.b();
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
        f37 f37Var = this.j3;
        boolean g = f37Var.g();
        a66 currentLayoutManager = f37Var.getCurrentLayoutManager();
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
        if (f37Var.J) {
            f37Var.I = true;
            currentLayoutManager.g1(0, 100000);
            super.onLayout(false, i, i2, i3, i4);
            f37Var.I = false;
            f37Var.J = false;
        } else if (M0 != -1 && i7 == this.h3 && i8 - this.i3 != 0) {
            f37Var.I = true;
            currentLayoutManager.h1(M0, i5, false);
            super.onLayout(false, i, i2, i3, i4);
            f37Var.I = false;
        }
        this.i3 = i8;
        this.h3 = i7;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        f37 f37Var = this.j3;
        qw7 qw7Var = f37Var.e;
        if (qw7Var != null) {
            qw7Var.d = Integer.valueOf(size);
            sb sbVar = qw7Var.e;
            if (sbVar != null) {
                sbVar.requestLayout();
            }
        }
        float min = (int) Math.min(gl.M(126.0f), gl.q.y * 0.22f);
        f37Var.w = min;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size + ((int) min), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        f37 f37Var = this.j3;
        qw7 qw7Var = f37Var.e;
        boolean z = f37Var.c.t;
        boolean z2 = this.g3;
        if (z) {
            if (!z2 && qw7Var != null && qw7Var.e != null && qw7Var.f && motionEvent.getY() > qw7Var.e.getTop()) {
                return false;
            }
        } else if (!z2 && qw7Var != null && qw7Var.e != null && qw7Var.f && motionEvent.getY() < qw7Var.e.getBottom()) {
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
        f37 f37Var = this.j3;
        f37Var.invalidate();
        f37Var.b();
    }
}
