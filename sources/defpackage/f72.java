package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class f72 extends m42 {
    public final n94 M;
    public final un9 N;
    public final bi6 O;
    public final HorizontalScrollView P;
    public final boolean Q;

    public f72(y42 y42Var, Context context, z6c z6cVar, boolean z) {
        super(y42Var, z6cVar, context);
        this.Q = z;
        this.n = true;
        e eVar = y42Var.n1;
        boolean z2 = !z ? 1 : 0;
        n94 n94Var = new n94(eVar, z2, z, false, getContext(), true, null, null, false, z6cVar, false, true);
        this.M = n94Var;
        n94Var.A0 = false;
        n94Var.H(z2, z, false, false);
        n94Var.q2 = true;
        e74 e74Var = n94Var.y;
        if (e74Var != null) {
            e74Var.setVisibility(8);
        }
        n94Var.r2 = true;
        ImageView imageView = n94Var.H;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        n94Var.U2 = true;
        addView(n94Var, eff.c(-1.0f, -1));
        HorizontalScrollView x = n94Var.x(z2 ? 1 : 0);
        this.P = x;
        un9 v = n94Var.v(z2 ? 1 : 0);
        this.N = v;
        v.l(new x(this, (byte) 22));
        this.O = (bi6) v.getLayoutManager();
        a(v);
        x.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override
    public final void M(int i, int i2) {
        int i3;
        y42 y42Var = this.d;
        ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = y42Var.N0();
        if (y42Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        int M = i3 - cn.M(52.0f);
        if (M < 0) {
            M = 0;
        }
        int M2 = cn.M(36.0f) + M;
        un9 un9Var = this.N;
        if (un9Var.getPaddingTop() != M2) {
            un9Var.setPadding(cn.M(6.0f), M2, cn.M(6.0f), cn.M(48.0f));
        }
    }

    @Override
    public final void T(m42 m42Var) {
        int i;
        try {
            this.d.k2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        if (this.Q) {
            i = 2131745208;
        } else {
            i = 2131745214;
        }
        setHeaderTitle(uo6.M0(i, null));
        this.O.g1(0, 0);
    }

    @Override
    public final void V() {
        this.N.E0(0);
    }

    @Override
    public int getCurrentItemTop() {
        un9 un9Var = this.N;
        if (un9Var.getChildCount() <= 0) {
            un9Var.setTopGlowOffset(un9Var.getPaddingTop());
            return Integer.MAX_VALUE;
        }
        View childAt = un9Var.getChildAt(0);
        en9 en9Var = (en9) un9Var.J(childAt);
        int top = childAt.getTop() - cn.M(36.0f);
        int M = cn.M(7.0f);
        if (top < cn.M(7.0f) || en9Var == null || en9Var.b() != 0) {
            top = M;
        }
        un9Var.setTopGlowOffset(top);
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

    public void setDelegate(o84 o84Var) {
        this.M.setDelegate(o84Var);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
