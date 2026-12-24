package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class c52 extends i22 {
    public final n54 J;
    public final bi9 K;
    public final cc6 L;
    public final HorizontalScrollView M;
    public final boolean N;

    public c52(u22 u22Var, Context context, k0c k0cVar, boolean z) {
        super(u22Var, k0cVar, context);
        this.N = z;
        this.n = true;
        e eVar = u22Var.k1;
        boolean z2 = !z ? 1 : 0;
        n54 n54Var = new n54(eVar, z2, z, false, getContext(), true, null, null, false, k0cVar, false, true);
        this.J = n54Var;
        n54Var.x0 = false;
        n54Var.H(z2, z, false, false);
        n54Var.n2 = true;
        e34 e34Var = n54Var.y;
        if (e34Var != null) {
            e34Var.setVisibility(8);
        }
        n54Var.o2 = true;
        ImageView imageView = n54Var.E;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        n54Var.R2 = true;
        addView(n54Var, o6f.c(-1.0f, -1));
        HorizontalScrollView w = n54Var.w(z2 ? 1 : 0);
        this.M = w;
        bi9 v = n54Var.v(z2 ? 1 : 0);
        this.K = v;
        v.l(new y(this, (byte) 21));
        this.L = (cc6) v.getLayoutManager();
        a(v);
        w.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override
    public final void N(int i, int i2) {
        int i3;
        u22 u22Var = this.d;
        ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = u22Var.N0();
        if (u22Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        int M = i3 - bm.M(52.0f);
        if (M < 0) {
            M = 0;
        }
        int M2 = bm.M(36.0f) + M;
        bi9 bi9Var = this.K;
        if (bi9Var.getPaddingTop() != M2) {
            bi9Var.setPadding(bm.M(6.0f), M2, bm.M(6.0f), bm.M(48.0f));
        }
    }

    @Override
    public final void T(i22 i22Var) {
        int i;
        try {
            this.d.h2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        if (this.N) {
            i = 2131745236;
        } else {
            i = 2131745242;
        }
        setHeaderTitle(wi6.M0(i, null));
        this.L.g1(0, 0);
    }

    @Override
    public final void V() {
        this.K.E0(0);
    }

    @Override
    public int getCurrentItemTop() {
        bi9 bi9Var = this.K;
        if (bi9Var.getChildCount() <= 0) {
            bi9Var.setTopGlowOffset(bi9Var.getPaddingTop());
            return Integer.MAX_VALUE;
        }
        View childAt = bi9Var.getChildAt(0);
        lh9 lh9Var = (lh9) bi9Var.J(childAt);
        int top = childAt.getTop() - bm.M(36.0f);
        int M = bm.M(7.0f);
        if (top < bm.M(7.0f) || lh9Var == null || lh9Var.b() != 0) {
            top = M;
        }
        bi9Var.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return bm.M(56.0f) + getListTopPadding();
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
    public final int r() {
        return 1;
    }

    public void setDelegate(o44 o44Var) {
        this.J.setDelegate(o44Var);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
