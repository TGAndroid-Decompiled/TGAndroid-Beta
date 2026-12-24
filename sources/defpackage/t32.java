package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class t32 extends i22 {
    public cv J;
    public int K;
    public r32 L;
    public qz0 M;
    public byte N;
    public dw2 O;

    @Override
    public final void N(int i, int i2) {
        int i3;
        cv cvVar = this.J;
        qz0 qz0Var = this.M;
        u22 u22Var = this.d;
        if (u22Var.m()) {
            this.N = (byte) 4;
        } else if (u22Var.o()) {
            this.N = (byte) 4;
        } else {
            this.N = (byte) 3;
        }
        ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = u22Var.N0();
        int M = ((i - bm.M(12.0f)) - bm.M(10.0f)) / this.N;
        if (this.K != M) {
            this.K = M;
            qz0Var.f();
        }
        this.L.x1(Math.max(1, ((this.N - 1) * bm.M(5.0f)) + (M * this.N)));
        ((ArrayList) qz0Var.e).size();
        u22Var.N0();
        if (u22Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        int M2 = i3 - bm.M(52.0f);
        if (M2 < 0) {
            M2 = 0;
        }
        if (cvVar.getPaddingTop() != M2) {
            cvVar.setPadding(bm.M(6.0f), M2, bm.M(6.0f), bm.M(48.0f));
        }
    }

    @Override
    public final void T(i22 i22Var) {
        try {
            this.d.h2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        setHeaderTitle(wi6.M0(2131745247, null));
        this.L.g1(0, 0);
    }

    @Override
    public final void V() {
        this.J.E0(0);
    }

    @Override
    public int getCurrentItemTop() {
        cv cvVar = this.J;
        if (cvVar.getChildCount() <= 0) {
            cvVar.setTopGlowOffset(cvVar.getPaddingTop());
            return Integer.MAX_VALUE;
        }
        View childAt = cvVar.getChildAt(0);
        lh9 lh9Var = (lh9) cvVar.J(childAt);
        int top = childAt.getTop();
        int M = bm.M(7.0f);
        if (top < bm.M(7.0f) || lh9Var == null || lh9Var.b() != 0) {
            top = M;
        }
        cvVar.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return bm.M(56.0f) + getListTopPadding();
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
    public final int r() {
        return 1;
    }

    public void setDelegate(dw2 dw2Var) {
        this.O = dw2Var;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
