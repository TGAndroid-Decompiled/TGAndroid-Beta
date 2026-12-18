package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class b52 extends r32 {
    public ev M;
    public int N;
    public z42 O;
    public i01 P;
    public byte Q;
    public lx2 R;

    @Override
    public final void M(int i, int i2) {
        int i3;
        ev evVar = this.M;
        i01 i01Var = this.P;
        d42 d42Var = this.d;
        if (d42Var.m()) {
            this.Q = (byte) 4;
        } else if (d42Var.o()) {
            this.Q = (byte) 4;
        } else {
            this.Q = (byte) 3;
        }
        ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = d42Var.N0();
        int M = ((i - cm.M(12.0f)) - cm.M(10.0f)) / this.Q;
        if (this.N != M) {
            this.N = M;
            i01Var.f();
        }
        this.O.x1(Math.max(1, ((this.Q - 1) * cm.M(5.0f)) + (M * this.Q)));
        ((ArrayList) i01Var.e).size();
        d42Var.N0();
        if (d42Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        int M2 = i3 - cm.M(52.0f);
        if (M2 < 0) {
            M2 = 0;
        }
        if (evVar.getPaddingTop() != M2) {
            evVar.setPadding(cm.M(6.0f), M2, cm.M(6.0f), cm.M(48.0f));
        }
    }

    @Override
    public final void T(r32 r32Var) {
        try {
            this.d.k2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        setHeaderTitle(on6.M0(2131745261, null));
        this.O.g1(0, 0);
    }

    @Override
    public final void V() {
        this.M.E0(0);
    }

    @Override
    public int getCurrentItemTop() {
        ev evVar = this.M;
        if (evVar.getChildCount() <= 0) {
            evVar.setTopGlowOffset(evVar.getPaddingTop());
            return Integer.MAX_VALUE;
        }
        View childAt = evVar.getChildAt(0);
        lm9 lm9Var = (lm9) evVar.J(childAt);
        int top = childAt.getTop();
        int M = cm.M(7.0f);
        if (top < cm.M(7.0f) || lm9Var == null || lm9Var.b() != 0) {
            top = M;
        }
        evVar.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return cm.M(56.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.M.getPaddingTop();
    }

    @Override
    public final void j(ArrayList arrayList) {
        arrayList.add(this.M);
    }

    @Override
    public final int r() {
        return 1;
    }

    public void setDelegate(lx2 lx2Var) {
        this.R = lx2Var;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
