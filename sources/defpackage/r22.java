package defpackage;

import android.view.View;
public final class r22 extends k12 {
    public fu n;
    public int r;
    public ar0 s;
    public my0 w;
    public byte x;
    public yt2 y;

    @Override
    public final void C(int r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r22.C(int, int):void");
    }

    @Override
    public final void H(k12 k12Var) {
        s12 s12Var = this.b;
        try {
            s12Var.U2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        s12Var.U2.setTitle(sc6.M0(2131745383, null));
        this.s.g1(0, 0);
    }

    @Override
    public final void J() {
        this.n.B0(0);
    }

    @Override
    public int getCurrentItemTop() {
        fu fuVar = this.n;
        if (fuVar.getChildCount() <= 0) {
            fuVar.setTopGlowOffset(fuVar.getPaddingTop());
            return Integer.MAX_VALUE;
        }
        View childAt = fuVar.getChildAt(0);
        v89 v89Var = (v89) fuVar.H(childAt);
        int top = childAt.getTop();
        int M = gl.M(7.0f);
        if (top < gl.M(7.0f) || v89Var == null || v89Var.b() != 0) {
            top = M;
        }
        fuVar.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return gl.M(56.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.n.getPaddingTop();
    }

    @Override
    public final int j() {
        return 1;
    }

    public void setDelegate(yt2 yt2Var) {
        this.y = yt2Var;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.b.b.invalidate();
        invalidate();
    }
}
