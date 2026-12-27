package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
public final class cf7 extends oo9 {
    public boolean i3;
    public boolean j3;
    public int k3;
    public int l3;
    public final df7 m3;

    public cf7(df7 df7Var, Context context, krd krdVar) {
        super(context, krdVar);
        this.m3 = df7Var;
        setOnScrollListener(new ts2(this, (byte) 27));
        i(new kt(this, (byte) 9));
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        df7 df7Var = this.m3;
        ue7 ue7Var = df7Var.f;
        hb8 hb8Var = df7Var.e;
        boolean z2 = df7Var.c.t;
        boolean z3 = this.j3;
        if (!z2 ? z3 || hb8Var == null || hb8Var.e == null || !hb8Var.f || motionEvent.getY() >= hb8Var.e.getBottom() : z3 || hb8Var == null || hb8Var.e == null || !hb8Var.f || motionEvent.getY() <= hb8Var.e.getTop()) {
            if (!this.i3 && h13.e().h(motionEvent, df7Var.b, null, this.r2)) {
                z = true;
            } else {
                z = false;
            }
            if (((ue7Var.N() && motionEvent.getAction() == 0) || motionEvent.getAction() == 2) && ue7Var.N()) {
                if (ue7Var.r0 == null) {
                    d74 d74Var = new d74(ue7Var, ue7Var.f, ue7Var.n, ue7Var.r, (byte) 1);
                    ue7Var.r0 = d74Var;
                    d74Var.a();
                }
                ue7Var.r0.b();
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
        df7 df7Var = this.m3;
        boolean g = df7Var.g();
        xh6 currentLayoutManager = df7Var.getCurrentLayoutManager();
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
        if (df7Var.M) {
            df7Var.L = true;
            currentLayoutManager.g1(0, 100000);
            super.onLayout(false, i, i2, i3, i4);
            df7Var.L = false;
            df7Var.M = false;
        } else if (M0 != -1 && i7 == this.k3 && i8 - this.l3 != 0) {
            df7Var.L = true;
            currentLayoutManager.h1(M0, i5, false);
            super.onLayout(false, i, i2, i3, i4);
            df7Var.L = false;
        }
        this.l3 = i8;
        this.k3 = i7;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        df7 df7Var = this.m3;
        hb8 hb8Var = df7Var.e;
        if (hb8Var != null) {
            hb8Var.d = Integer.valueOf(size);
            wb wbVar = hb8Var.e;
            if (wbVar != null) {
                wbVar.requestLayout();
            }
        }
        float min = (int) Math.min(an.M(126.0f), an.q.y * 0.22f);
        df7Var.w = min;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size + ((int) min), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        df7 df7Var = this.m3;
        hb8 hb8Var = df7Var.e;
        boolean z = df7Var.c.t;
        boolean z2 = this.j3;
        if (z) {
            if (!z2 && hb8Var != null && hb8Var.e != null && hb8Var.f && motionEvent.getY() > hb8Var.e.getTop()) {
                return false;
            }
        } else if (!z2 && hb8Var != null && hb8Var.e != null && hb8Var.f && motionEvent.getY() < hb8Var.e.getBottom()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void q0(int i) {
        df7 df7Var = this.m3;
        df7Var.invalidate();
        df7Var.b();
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
        df7 df7Var = this.m3;
        df7Var.invalidate();
        df7Var.b();
    }
}
