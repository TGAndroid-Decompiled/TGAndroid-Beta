package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class e52 extends l22 {
    public final s44 J;
    public final mc9 K;
    public final w86 L;
    public final HorizontalScrollView M;
    public final boolean N;

    public e52(x22 x22Var, Context context, stb stbVar, boolean z) {
        super(x22Var, stbVar, context);
        this.N = z;
        this.n = true;
        e eVar = x22Var.k1;
        boolean z2 = !z ? 1 : 0;
        s44 s44Var = new s44(eVar, z2, z, false, getContext(), true, null, null, false, stbVar, false, true);
        this.J = s44Var;
        s44Var.x0 = false;
        s44Var.I(z2, z, false, false);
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
        addView(s44Var, sye.c(-1.0f, -1));
        HorizontalScrollView w = s44Var.w(z2 ? 1 : 0);
        this.M = w;
        mc9 v = s44Var.v(z2 ? 1 : 0);
        this.K = v;
        v.j(new y(this, (byte) 21));
        this.L = (w86) v.getLayoutManager();
        a(v);
        w.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override
    public final void N(int i, int i2) {
        int i3;
        x22 x22Var = this.d;
        ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = x22Var.N0();
        if (x22Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        int M = i3 - pl.M(52.0f);
        if (M < 0) {
            M = 0;
        }
        int M2 = pl.M(36.0f) + M;
        mc9 mc9Var = this.K;
        if (mc9Var.getPaddingTop() != M2) {
            mc9Var.setPadding(pl.M(6.0f), M2, pl.M(6.0f), pl.M(48.0f));
        }
    }

    @Override
    public final void T(l22 l22Var) {
        int i;
        try {
            this.d.h2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        if (this.N) {
            i = 2131745364;
        } else {
            i = 2131745370;
        }
        setHeaderTitle(qf6.M0(i, null));
        this.L.g1(0, 0);
    }

    @Override
    public final void V() {
        this.K.C0(0);
    }

    @Override
    public int getCurrentItemTop() {
        mc9 mc9Var = this.K;
        if (mc9Var.getChildCount() <= 0) {
            mc9Var.setTopGlowOffset(mc9Var.getPaddingTop());
            return Integer.MAX_VALUE;
        }
        View childAt = mc9Var.getChildAt(0);
        wb9 wb9Var = (wb9) mc9Var.H(childAt);
        int top = childAt.getTop() - pl.M(36.0f);
        int M = pl.M(7.0f);
        if (top < pl.M(7.0f) || wb9Var == null || wb9Var.b() != 0) {
            top = M;
        }
        mc9Var.setTopGlowOffset(top);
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
