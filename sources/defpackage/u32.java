package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class u32 extends k22 {
    public ru J;
    public int K;
    public xr0 L;
    public jz0 M;
    public byte N;
    public lv2 O;

    @Override
    public final void N(int i, int i2) {
        int i3;
        ru ruVar = this.J;
        jz0 jz0Var = this.M;
        w22 w22Var = this.d;
        if (w22Var.m()) {
            this.N = (byte) 4;
        } else if (w22Var.o()) {
            this.N = (byte) 4;
        } else {
            this.N = (byte) 3;
        }
        ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = w22Var.N0();
        int M = ((i - ol.M(12.0f)) - ol.M(10.0f)) / this.N;
        if (this.K != M) {
            this.K = M;
            jz0Var.f();
        }
        this.L.x1(Math.max(1, ((this.N - 1) * ol.M(5.0f)) + (M * this.N)));
        ((ArrayList) jz0Var.e).size();
        w22Var.N0();
        if (w22Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        int M2 = i3 - ol.M(52.0f);
        if (M2 < 0) {
            M2 = 0;
        }
        if (ruVar.getPaddingTop() != M2) {
            ruVar.setPadding(ol.M(6.0f), M2, ol.M(6.0f), ol.M(48.0f));
        }
    }

    @Override
    public final void T(k22 k22Var) {
        try {
            this.d.h2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        setHeaderTitle(of6.M0(2131745378, null));
        this.L.g1(0, 0);
    }

    @Override
    public final void V() {
        this.J.C0(0);
    }

    @Override
    public int getCurrentItemTop() {
        ru ruVar = this.J;
        if (ruVar.getChildCount() <= 0) {
            ruVar.setTopGlowOffset(ruVar.getPaddingTop());
            return Integer.MAX_VALUE;
        }
        View childAt = ruVar.getChildAt(0);
        vb9 vb9Var = (vb9) ruVar.H(childAt);
        int top = childAt.getTop();
        int M = ol.M(7.0f);
        if (top < ol.M(7.0f) || vb9Var == null || vb9Var.b() != 0) {
            top = M;
        }
        ruVar.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return ol.M(56.0f) + getListTopPadding();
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

    public void setDelegate(lv2 lv2Var) {
        this.O = lv2Var;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
