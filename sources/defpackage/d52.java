package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class d52 extends k22 {
    public final s44 J;
    public final td9 K;
    public final g96 L;
    public final HorizontalScrollView M;
    public final boolean N;

    public d52(w22 w22Var, Context context, hvb hvbVar, boolean z) {
        super(w22Var, hvbVar, context);
        this.N = z;
        this.n = true;
        e eVar = w22Var.k1;
        boolean z2 = !z ? 1 : 0;
        s44 s44Var = new s44(eVar, z2, z, false, getContext(), true, null, null, false, hvbVar, false, true);
        this.J = s44Var;
        s44Var.x0 = false;
        s44Var.H(z2, z, false, false);
        s44Var.o2 = true;
        i24 i24Var = s44Var.y;
        if (i24Var != null) {
            i24Var.setVisibility(8);
        }
        s44Var.p2 = true;
        ImageView imageView = s44Var.E;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        s44Var.S2 = true;
        addView(s44Var, j0f.c(-1.0f, -1));
        HorizontalScrollView w = s44Var.w(z2 ? 1 : 0);
        this.M = w;
        td9 v = s44Var.v(z2 ? 1 : 0);
        this.K = v;
        v.j(new y(this, (byte) 21));
        this.L = (g96) v.getLayoutManager();
        a(v);
        w.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override
    public final void N(int i, int i2) {
        int i3;
        w22 w22Var = this.d;
        ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = w22Var.N0();
        if (w22Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        int M = i3 - pl.M(52.0f);
        if (M < 0) {
            M = 0;
        }
        int M2 = pl.M(36.0f) + M;
        td9 td9Var = this.K;
        if (td9Var.getPaddingTop() != M2) {
            td9Var.setPadding(pl.M(6.0f), M2, pl.M(6.0f), pl.M(48.0f));
        }
    }

    @Override
    public final void T(k22 k22Var) {
        int i;
        try {
            this.d.h2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        if (this.N) {
            i = 2131745324;
        } else {
            i = 2131745330;
        }
        setHeaderTitle(ag6.M0(i, null));
        this.L.g1(0, 0);
    }

    @Override
    public final void V() {
        this.K.C0(0);
    }

    @Override
    public int getCurrentItemTop() {
        td9 td9Var = this.K;
        if (td9Var.getChildCount() <= 0) {
            td9Var.setTopGlowOffset(td9Var.getPaddingTop());
            return Integer.MAX_VALUE;
        }
        View childAt = td9Var.getChildAt(0);
        dd9 dd9Var = (dd9) td9Var.H(childAt);
        int top = childAt.getTop() - pl.M(36.0f);
        int M = pl.M(7.0f);
        if (top < pl.M(7.0f) || dd9Var == null || dd9Var.b() != 0) {
            top = M;
        }
        td9Var.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return pl.M(56.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.K.getPaddingTop();
    }

    @Override
    public final void j(ArrayList arrayList) {
        arrayList.add(this.J);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.M.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override
    public final int q() {
        return 1;
    }

    public void setDelegate(t34 t34Var) {
        this.J.setDelegate(t34Var);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
