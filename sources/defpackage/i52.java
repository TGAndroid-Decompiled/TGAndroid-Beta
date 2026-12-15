package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class i52 extends p22 {
    public final o54 J;
    public final dg9 K;
    public final nb6 L;
    public final HorizontalScrollView M;
    public final boolean N;

    public i52(b32 b32Var, Context context, yxb yxbVar, boolean z) {
        super(b32Var, yxbVar, context);
        this.N = z;
        this.n = true;
        e eVar = b32Var.k1;
        boolean z2 = !z ? 1 : 0;
        o54 o54Var = new o54(eVar, z2, z, false, getContext(), true, null, null, false, yxbVar, false, true);
        this.J = o54Var;
        o54Var.x0 = false;
        o54Var.I(z2, z, false, false);
        o54Var.o2 = true;
        e34 e34Var = o54Var.y;
        if (e34Var != null) {
            e34Var.setVisibility(8);
        }
        o54Var.p2 = true;
        ImageView imageView = o54Var.E;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        o54Var.S2 = true;
        addView(o54Var, h3f.c(-1.0f, -1));
        HorizontalScrollView x = o54Var.x(z2 ? 1 : 0);
        this.M = x;
        dg9 w = o54Var.w(z2 ? 1 : 0);
        this.K = w;
        w.k(new y(this, (byte) 21));
        this.L = (nb6) w.getLayoutManager();
        a(w);
        x.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override
    public final void O(int i, int i2) {
        int i3;
        b32 b32Var = this.d;
        ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = b32Var.N0();
        if (b32Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        int M = i3 - bm.M(52.0f);
        if (M < 0) {
            M = 0;
        }
        int M2 = bm.M(36.0f) + M;
        dg9 dg9Var = this.K;
        if (dg9Var.getPaddingTop() != M2) {
            dg9Var.setPadding(bm.M(6.0f), M2, bm.M(6.0f), bm.M(48.0f));
        }
    }

    @Override
    public final void U(p22 p22Var) {
        int i;
        try {
            this.d.h2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        if (this.N) {
            i = 2131745286;
        } else {
            i = 2131745292;
        }
        setHeaderTitle(hi6.M0(i, null));
        this.L.g1(0, 0);
    }

    @Override
    public final void W() {
        this.K.D0(0);
    }

    @Override
    public int getCurrentItemTop() {
        dg9 dg9Var = this.K;
        if (dg9Var.getChildCount() <= 0) {
            dg9Var.setTopGlowOffset(dg9Var.getPaddingTop());
            return Integer.MAX_VALUE;
        }
        View childAt = dg9Var.getChildAt(0);
        nf9 nf9Var = (nf9) dg9Var.I(childAt);
        int top = childAt.getTop() - bm.M(36.0f);
        int M = bm.M(7.0f);
        if (top < bm.M(7.0f) || nf9Var == null || nf9Var.b() != 0) {
            top = M;
        }
        dg9Var.setTopGlowOffset(top);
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

    public void setDelegate(p44 p44Var) {
        this.J.setDelegate(p44Var);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
