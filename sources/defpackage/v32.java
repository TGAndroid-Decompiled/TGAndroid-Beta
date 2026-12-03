package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class v32 extends l22 {
    public su J;
    public int K;
    public yr0 L;
    public kz0 M;
    public byte N;
    public mv2 O;

    @Override
    public final void N(int i, int i2) {
        int i3;
        su suVar = this.J;
        kz0 kz0Var = this.M;
        x22 x22Var = this.d;
        if (x22Var.m()) {
            this.N = (byte) 4;
        } else if (x22Var.o()) {
            this.N = (byte) 4;
        } else {
            this.N = (byte) 3;
        }
        ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = x22Var.N0();
        int M = ((i - pl.M(12.0f)) - pl.M(10.0f)) / this.N;
        if (this.K != M) {
            this.K = M;
            kz0Var.f();
        }
        this.L.x1(Math.max(1, ((this.N - 1) * pl.M(5.0f)) + (M * this.N)));
        ((ArrayList) kz0Var.e).size();
        x22Var.N0();
        if (x22Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        int M2 = i3 - pl.M(52.0f);
        if (M2 < 0) {
            M2 = 0;
        }
        if (suVar.getPaddingTop() != M2) {
            suVar.setPadding(pl.M(6.0f), M2, pl.M(6.0f), pl.M(48.0f));
        }
    }

    @Override
    public final void T(l22 l22Var) {
        try {
            this.d.h2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        setHeaderTitle(qf6.M0(2131745376, null));
        this.L.g1(0, 0);
    }

    @Override
    public final void V() {
        this.J.C0(0);
    }

    @Override
    public int getCurrentItemTop() {
        su suVar = this.J;
        if (suVar.getChildCount() <= 0) {
            suVar.setTopGlowOffset(suVar.getPaddingTop());
            return Integer.MAX_VALUE;
        }
        View childAt = suVar.getChildAt(0);
        wb9 wb9Var = (wb9) suVar.H(childAt);
        int top = childAt.getTop();
        int M = pl.M(7.0f);
        if (top < pl.M(7.0f) || wb9Var == null || wb9Var.b() != 0) {
            top = M;
        }
        suVar.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return pl.M(56.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.J.getPaddingTop();
    }

    @Override
    public final void j(ArrayList arrayList) {
        arrayList.add(this.J);
    }

    @Override
    public final int q() {
        return 1;
    }

    public void setDelegate(mv2 mv2Var) {
        this.O = mv2Var;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
