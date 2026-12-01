package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class q42 extends x12 {
    public final x34 J;
    public final tb9 K;
    public final b86 L;
    public final HorizontalScrollView M;
    public final boolean N;

    public q42(j22 j22Var, Context context, ysb ysbVar, boolean z) {
        super(j22Var, ysbVar, context);
        this.N = z;
        this.n = true;
        e eVar = j22Var.k1;
        boolean z2 = !z ? 1 : 0;
        x34 x34Var = new x34(eVar, z2, z, false, getContext(), true, null, null, false, ysbVar, false, true);
        this.J = x34Var;
        x34Var.x0 = false;
        x34Var.I(z2, z, false, false);
        x34Var.o2 = true;
        n14 n14Var = x34Var.y;
        if (n14Var != null) {
            n14Var.setVisibility(8);
        }
        x34Var.p2 = true;
        ImageView imageView = x34Var.E;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        x34Var.S2 = true;
        addView(x34Var, uxe.c(-1.0f, -1));
        HorizontalScrollView x = x34Var.x(z2 ? 1 : 0);
        this.M = x;
        tb9 w = x34Var.w(z2 ? 1 : 0);
        this.K = w;
        w.j(new y(this, (byte) 21));
        this.L = (b86) w.getLayoutManager();
        a(w);
        x.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override
    public final void N(int i, int i2) {
        int i3;
        j22 j22Var = this.d;
        ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = j22Var.N0();
        if (j22Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        int M = i3 - gl.M(52.0f);
        if (M < 0) {
            M = 0;
        }
        int M2 = gl.M(36.0f) + M;
        tb9 tb9Var = this.K;
        if (tb9Var.getPaddingTop() != M2) {
            tb9Var.setPadding(gl.M(6.0f), M2, gl.M(6.0f), gl.M(48.0f));
        }
    }

    @Override
    public final void T(x12 x12Var) {
        int i;
        try {
            this.d.h2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        if (this.N) {
            i = 2131745372;
        } else {
            i = 2131745378;
        }
        setHeaderTitle(ve6.M0(i, null));
        this.L.g1(0, 0);
    }

    @Override
    public final void V() {
        this.K.C0(0);
    }

    @Override
    public int getCurrentItemTop() {
        tb9 tb9Var = this.K;
        if (tb9Var.getChildCount() <= 0) {
            tb9Var.setTopGlowOffset(tb9Var.getPaddingTop());
            return Integer.MAX_VALUE;
        }
        View childAt = tb9Var.getChildAt(0);
        db9 db9Var = (db9) tb9Var.H(childAt);
        int top = childAt.getTop() - gl.M(36.0f);
        int M = gl.M(7.0f);
        if (top < gl.M(7.0f) || db9Var == null || db9Var.b() != 0) {
            top = M;
        }
        tb9Var.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return gl.M(56.0f) + getListTopPadding();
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

    public void setDelegate(y24 y24Var) {
        this.J.setDelegate(y24Var);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
