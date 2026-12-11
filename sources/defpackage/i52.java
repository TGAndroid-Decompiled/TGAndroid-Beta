package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class i52 extends p22 {
    public final y44 J;
    public final ye9 K;
    public final pa6 L;
    public final HorizontalScrollView M;
    public final boolean N;

    public i52(b32 b32Var, Context context, ewb ewbVar, boolean z) {
        super(b32Var, ewbVar, context);
        this.N = z;
        this.n = true;
        e eVar = b32Var.k1;
        boolean z2 = !z ? 1 : 0;
        y44 y44Var = new y44(eVar, z2, z, false, getContext(), true, null, null, false, ewbVar, false, true);
        this.J = y44Var;
        y44Var.x0 = false;
        y44Var.H(z2, z, false, false);
        y44Var.o2 = true;
        o24 o24Var = y44Var.y;
        if (o24Var != null) {
            o24Var.setVisibility(8);
        }
        y44Var.p2 = true;
        ImageView imageView = y44Var.E;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        y44Var.S2 = true;
        addView(y44Var, b1f.c(-1.0f, -1));
        HorizontalScrollView x = y44Var.x(z2 ? 1 : 0);
        this.M = x;
        ye9 w = y44Var.w(z2 ? 1 : 0);
        this.K = w;
        w.j(new y(this, (byte) 21));
        this.L = (pa6) w.getLayoutManager();
        a(w);
        x.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override
    public final void N(int i, int i2) {
        int i3;
        b32 b32Var = this.d;
        ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = b32Var.N0();
        if (b32Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        int M = i3 - am.M(52.0f);
        if (M < 0) {
            M = 0;
        }
        int M2 = am.M(36.0f) + M;
        ye9 ye9Var = this.K;
        if (ye9Var.getPaddingTop() != M2) {
            ye9Var.setPadding(am.M(6.0f), M2, am.M(6.0f), am.M(48.0f));
        }
    }

    @Override
    public final void T(p22 p22Var) {
        int i;
        try {
            this.d.h2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        if (this.N) {
            i = 2131745302;
        } else {
            i = 2131745308;
        }
        setHeaderTitle(jh6.M0(i, null));
        this.L.g1(0, 0);
    }

    @Override
    public final void V() {
        this.K.C0(0);
    }

    @Override
    public int getCurrentItemTop() {
        ye9 ye9Var = this.K;
        if (ye9Var.getChildCount() <= 0) {
            ye9Var.setTopGlowOffset(ye9Var.getPaddingTop());
            return Integer.MAX_VALUE;
        }
        View childAt = ye9Var.getChildAt(0);
        ie9 ie9Var = (ie9) ye9Var.H(childAt);
        int top = childAt.getTop() - am.M(36.0f);
        int M = am.M(7.0f);
        if (top < am.M(7.0f) || ie9Var == null || ie9Var.b() != 0) {
            top = M;
        }
        ye9Var.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return am.M(56.0f) + getListTopPadding();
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

    public void setDelegate(z34 z34Var) {
        this.J.setDelegate(z34Var);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
