package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class k62 extends r32 {
    public final i84 M;
    public final bn9 N;
    public final ug6 O;
    public final HorizontalScrollView P;
    public final boolean Q;

    public k62(d42 d42Var, Context context, f6c f6cVar, boolean z) {
        super(d42Var, f6cVar, context);
        this.Q = z;
        this.n = true;
        e eVar = d42Var.n1;
        boolean z2 = !z ? 1 : 0;
        i84 i84Var = new i84(eVar, z2, z, false, getContext(), true, null, null, false, f6cVar, false, true);
        this.M = i84Var;
        i84Var.A0 = false;
        i84Var.G(z2, z, false, false);
        i84Var.q2 = true;
        z54 z54Var = i84Var.y;
        if (z54Var != null) {
            z54Var.setVisibility(8);
        }
        i84Var.r2 = true;
        ImageView imageView = i84Var.H;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        i84Var.U2 = true;
        addView(i84Var, zdf.c(-1.0f, -1));
        HorizontalScrollView w = i84Var.w(z2 ? 1 : 0);
        this.P = w;
        bn9 v = i84Var.v(z2 ? 1 : 0);
        this.N = v;
        v.l(new x(this, (byte) 21));
        this.O = (ug6) v.getLayoutManager();
        a(v);
        w.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override
    public final void M(int i, int i2) {
        int i3;
        d42 d42Var = this.d;
        ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = d42Var.N0();
        if (d42Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        int M = i3 - cm.M(52.0f);
        if (M < 0) {
            M = 0;
        }
        int M2 = cm.M(36.0f) + M;
        bn9 bn9Var = this.N;
        if (bn9Var.getPaddingTop() != M2) {
            bn9Var.setPadding(cm.M(6.0f), M2, cm.M(6.0f), cm.M(48.0f));
        }
    }

    @Override
    public final void T(r32 r32Var) {
        int i;
        try {
            this.d.k2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        if (this.Q) {
            i = 2131745250;
        } else {
            i = 2131745256;
        }
        setHeaderTitle(on6.M0(i, null));
        this.O.g1(0, 0);
    }

    @Override
    public final void V() {
        this.N.E0(0);
    }

    @Override
    public int getCurrentItemTop() {
        bn9 bn9Var = this.N;
        if (bn9Var.getChildCount() <= 0) {
            bn9Var.setTopGlowOffset(bn9Var.getPaddingTop());
            return Integer.MAX_VALUE;
        }
        View childAt = bn9Var.getChildAt(0);
        lm9 lm9Var = (lm9) bn9Var.J(childAt);
        int top = childAt.getTop() - cm.M(36.0f);
        int M = cm.M(7.0f);
        if (top < cm.M(7.0f) || lm9Var == null || lm9Var.b() != 0) {
            top = M;
        }
        bn9Var.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return cm.M(56.0f) + getListTopPadding();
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

    public void setDelegate(j74 j74Var) {
        this.M.setDelegate(j74Var);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
