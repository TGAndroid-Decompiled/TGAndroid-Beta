package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class h72 extends o42 {
    public final p94 M;
    public final uo9 N;
    public final di6 O;
    public final HorizontalScrollView P;
    public final boolean Q;

    public h72(a52 a52Var, Context context, h8c h8cVar, boolean z) {
        super(a52Var, h8cVar, context);
        this.Q = z;
        this.n = true;
        e eVar = a52Var.n1;
        boolean z2 = !z ? 1 : 0;
        p94 p94Var = new p94(eVar, z2, z, false, getContext(), true, null, null, false, h8cVar, false, true);
        this.M = p94Var;
        p94Var.A0 = false;
        p94Var.H(z2, z, false, false);
        p94Var.q2 = true;
        g74 g74Var = p94Var.y;
        if (g74Var != null) {
            g74Var.setVisibility(8);
        }
        p94Var.r2 = true;
        ImageView imageView = p94Var.H;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        p94Var.U2 = true;
        addView(p94Var, mgf.c(-1.0f, -1));
        HorizontalScrollView x = p94Var.x(z2 ? 1 : 0);
        this.P = x;
        uo9 v = p94Var.v(z2 ? 1 : 0);
        this.N = v;
        v.l(new x(this, (byte) 22));
        this.O = (di6) v.getLayoutManager();
        a(v);
        x.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override
    public final void M(int i, int i2) {
        int i3;
        a52 a52Var = this.d;
        ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = a52Var.N0();
        if (a52Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        int M = i3 - cn.M(52.0f);
        if (M < 0) {
            M = 0;
        }
        int M2 = cn.M(36.0f) + M;
        uo9 uo9Var = this.N;
        if (uo9Var.getPaddingTop() != M2) {
            uo9Var.setPadding(cn.M(6.0f), M2, cn.M(6.0f), cn.M(48.0f));
        }
    }

    @Override
    public final void T(o42 o42Var) {
        int i;
        try {
            this.d.k2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        if (this.Q) {
            i = 2131745205;
        } else {
            i = 2131745211;
        }
        setHeaderTitle(xo6.M0(i, null));
        this.O.g1(0, 0);
    }

    @Override
    public final void V() {
        this.N.E0(0);
    }

    @Override
    public int getCurrentItemTop() {
        uo9 uo9Var = this.N;
        if (uo9Var.getChildCount() <= 0) {
            uo9Var.setTopGlowOffset(uo9Var.getPaddingTop());
            return Integer.MAX_VALUE;
        }
        View childAt = uo9Var.getChildAt(0);
        eo9 eo9Var = (eo9) uo9Var.J(childAt);
        int top = childAt.getTop() - cn.M(36.0f);
        int M = cn.M(7.0f);
        if (top < cn.M(7.0f) || eo9Var == null || eo9Var.b() != 0) {
            top = M;
        }
        uo9Var.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return cn.M(56.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.N.getPaddingTop();
    }

    @Override
    public final void j(ArrayList arrayList) {
        arrayList.add(this.M);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.P.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override
    public final int r() {
        return 1;
    }

    public void setDelegate(q84 q84Var) {
        this.M.setDelegate(q84Var);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
