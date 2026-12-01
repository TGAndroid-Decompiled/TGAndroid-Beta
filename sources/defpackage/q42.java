package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class q42 extends x12 {
    public final w34 J;
    public final qb9 K;
    public final a86 L;
    public final HorizontalScrollView M;
    public final boolean N;

    public q42(j22 j22Var, Context context, vsb vsbVar, boolean z) {
        super(j22Var, vsbVar, context);
        this.N = z;
        this.n = true;
        e eVar = j22Var.k1;
        boolean z2 = !z ? 1 : 0;
        w34 w34Var = new w34(eVar, z2, z, false, getContext(), true, null, null, false, vsbVar, false, true);
        this.J = w34Var;
        w34Var.x0 = false;
        w34Var.I(z2, z, false, false);
        w34Var.o2 = true;
        m14 m14Var = w34Var.y;
        if (m14Var != null) {
            m14Var.setVisibility(8);
        }
        w34Var.p2 = true;
        ImageView imageView = w34Var.E;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        w34Var.S2 = true;
        addView(w34Var, rxe.c(-1.0f, -1));
        HorizontalScrollView x = w34Var.x(z2 ? 1 : 0);
        this.M = x;
        qb9 w = w34Var.w(z2 ? 1 : 0);
        this.K = w;
        w.j(new y(this, (byte) 21));
        this.L = (a86) w.getLayoutManager();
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
        qb9 qb9Var = this.K;
        if (qb9Var.getPaddingTop() != M2) {
            qb9Var.setPadding(gl.M(6.0f), M2, gl.M(6.0f), gl.M(48.0f));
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
        setHeaderTitle(ue6.M0(i, null));
        this.L.g1(0, 0);
    }

    @Override
    public final void V() {
        this.K.C0(0);
    }

    @Override
    public int getCurrentItemTop() {
        qb9 qb9Var = this.K;
        if (qb9Var.getChildCount() <= 0) {
            qb9Var.setTopGlowOffset(qb9Var.getPaddingTop());
            return Integer.MAX_VALUE;
        }
        View childAt = qb9Var.getChildAt(0);
        ab9 ab9Var = (ab9) qb9Var.H(childAt);
        int top = childAt.getTop() - gl.M(36.0f);
        int M = gl.M(7.0f);
        if (top < gl.M(7.0f) || ab9Var == null || ab9Var.b() != 0) {
            top = M;
        }
        qb9Var.setTopGlowOffset(top);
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

    public void setDelegate(x24 x24Var) {
        this.J.setDelegate(x24Var);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
