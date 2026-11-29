package defpackage;

import android.view.View;
public final class n32 extends g22 {
    public fv n;
    public int r;
    public as0 s;
    public lz0 w;
    public byte x;
    public uu2 y;

    @Override
    public final void C(int r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n32.C(int, int):void");
    }

    @Override
    public final void H(g22 g22Var) {
        o22 o22Var = this.b;
        try {
            o22Var.U2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        o22Var.U2.setTitle(nd6.M0(2131745359, null));
        this.s.g1(0, 0);
    }

    @Override
    public final void J() {
        this.n.A0(0);
    }

    @Override
    public int getCurrentItemTop() {
        fv fvVar = this.n;
        if (fvVar.getChildCount() <= 0) {
            fvVar.setTopGlowOffset(fvVar.getPaddingTop());
            return Integer.MAX_VALUE;
        }
        View childAt = fvVar.getChildAt(0);
        e99 e99Var = (e99) fvVar.H(childAt);
        int top = childAt.getTop();
        int L = hm.L(7.0f);
        if (top < hm.L(7.0f) || e99Var == null || e99Var.b() != 0) {
            top = L;
        }
        fvVar.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return hm.L(56.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.n.getPaddingTop();
    }

    @Override
    public final int j() {
        return 1;
    }

    public void setDelegate(uu2 uu2Var) {
        this.y = uu2Var;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.b.b.invalidate();
        invalidate();
    }
}
