package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class a72 extends h42 {
    public final j94 M;
    public final oo9 N;
    public final xh6 O;
    public final HorizontalScrollView P;
    public final boolean Q;

    public a72(t42 t42Var, Context context, krd krdVar, boolean z) {
        super(t42Var, krdVar, context);
        this.Q = z;
        this.n = true;
        e eVar = t42Var.n1;
        boolean z2 = !z ? 1 : 0;
        j94 j94Var = new j94(eVar, z2, z, false, getContext(), true, null, null, false, krdVar, false, true);
        this.M = j94Var;
        j94Var.A0 = false;
        j94Var.G(z2, z, false, false);
        j94Var.q2 = true;
        a74 a74Var = j94Var.y;
        if (a74Var != null) {
            a74Var.setVisibility(8);
        }
        j94Var.r2 = true;
        ImageView imageView = j94Var.H;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        j94Var.U2 = true;
        addView(j94Var, tzg.c(-1.0f, -1));
        HorizontalScrollView w = j94Var.w(z2 ? 1 : 0);
        this.P = w;
        oo9 v = j94Var.v(z2 ? 1 : 0);
        this.N = v;
        v.l(new x(this, (byte) 22));
        this.O = (xh6) v.getLayoutManager();
        a(v);
        w.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override
    public final void L(int i, int i2) {
        int i3;
        t42 t42Var = this.d;
        ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = t42Var.N0();
        if (t42Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        int M = i3 - an.M(52.0f);
        if (M < 0) {
            M = 0;
        }
        int M2 = an.M(36.0f) + M;
        oo9 oo9Var = this.N;
        if (oo9Var.getPaddingTop() != M2) {
            oo9Var.setPadding(an.M(6.0f), M2, an.M(6.0f), an.M(48.0f));
        }
    }

    @Override
    public final void T(h42 h42Var) {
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
        setHeaderTitle(qo6.M0(i, null));
        this.O.g1(0, 0);
    }

    @Override
    public final void V() {
        this.N.E0(0);
    }

    @Override
    public int getCurrentItemTop() {
        oo9 oo9Var = this.N;
        if (oo9Var.getChildCount() <= 0) {
            oo9Var.setTopGlowOffset(oo9Var.getPaddingTop());
            return Integer.MAX_VALUE;
        }
        View childAt = oo9Var.getChildAt(0);
        yn9 yn9Var = (yn9) oo9Var.J(childAt);
        int top = childAt.getTop() - an.M(36.0f);
        int M = an.M(7.0f);
        if (top < an.M(7.0f) || yn9Var == null || yn9Var.b() != 0) {
            top = M;
        }
        oo9Var.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return an.M(56.0f) + getListTopPadding();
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

    public void setDelegate(k84 k84Var) {
        this.M.setDelegate(k84Var);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
