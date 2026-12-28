package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class t32 extends j22 {
    public ov M;
    public int N;
    public r32 O;
    public zq0 P;
    public byte Q;
    public ov2 R;

    @Override
    public final void M(int i, int i2) {
        int i3;
        ov ovVar = this.M;
        zq0 zq0Var = this.P;
        v22 v22Var = this.d;
        if (v22Var.m()) {
            this.Q = (byte) 4;
        } else if (v22Var.o()) {
            this.Q = (byte) 4;
        } else {
            this.Q = (byte) 3;
        }
        ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = v22Var.N0();
        int M = ((i - nm.M(12.0f)) - nm.M(10.0f)) / this.Q;
        if (this.N != M) {
            this.N = M;
            zq0Var.f();
        }
        this.O.x1(Math.max(1, ((this.Q - 1) * nm.M(5.0f)) + (M * this.Q)));
        ((ArrayList) zq0Var.d).size();
        v22Var.N0();
        if (v22Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        int M2 = i3 - nm.M(52.0f);
        if (M2 < 0) {
            M2 = 0;
        }
        if (ovVar.getPaddingTop() != M2) {
            ovVar.setPadding(nm.M(6.0f), M2, nm.M(6.0f), nm.M(48.0f));
        }
    }

    @Override
    public final void T(j22 j22Var) {
        try {
            this.d.k2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        setHeaderTitle(ki6.M0(2131745219, null));
        this.O.g1(0, 0);
    }

    @Override
    public final void V() {
        this.M.E0(0);
    }

    @Override
    public int getCurrentItemTop() {
        ov ovVar = this.M;
        if (ovVar.getChildCount() <= 0) {
            ovVar.setTopGlowOffset(ovVar.getPaddingTop());
            return Integer.MAX_VALUE;
        }
        View childAt = ovVar.getChildAt(0);
        ue9 ue9Var = (ue9) ovVar.J(childAt);
        int top = childAt.getTop();
        int M = nm.M(7.0f);
        if (top < nm.M(7.0f) || ue9Var == null || ue9Var.b() != 0) {
            top = M;
        }
        ovVar.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return nm.M(56.0f) + getListTopPadding();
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

    public void setDelegate(ov2 ov2Var) {
        this.R = ov2Var;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
