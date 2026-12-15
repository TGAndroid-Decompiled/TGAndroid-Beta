package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class i52 extends p22 {
    public final p54 J;
    public final eg9 K;
    public final ob6 L;
    public final HorizontalScrollView M;
    public final boolean N;

    public i52(b32 b32Var, Context context, ayb aybVar, boolean z) {
        super(b32Var, aybVar, context);
        this.N = z;
        this.n = true;
        e eVar = b32Var.k1;
        boolean z2 = !z ? 1 : 0;
        p54 p54Var = new p54(eVar, z2, z, false, getContext(), true, null, null, false, aybVar, false, true);
        this.J = p54Var;
        p54Var.x0 = false;
        p54Var.I(z2, z, false, false);
        p54Var.o2 = true;
        f34 f34Var = p54Var.y;
        if (f34Var != null) {
            f34Var.setVisibility(8);
        }
        p54Var.p2 = true;
        ImageView imageView = p54Var.E;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        p54Var.S2 = true;
        addView(p54Var, j3f.c(-1.0f, -1));
        HorizontalScrollView x = p54Var.x(z2 ? 1 : 0);
        this.M = x;
        eg9 w = p54Var.w(z2 ? 1 : 0);
        this.K = w;
        w.k(new y(this, (byte) 21));
        this.L = (ob6) w.getLayoutManager();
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
        eg9 eg9Var = this.K;
        if (eg9Var.getPaddingTop() != M2) {
            eg9Var.setPadding(bm.M(6.0f), M2, bm.M(6.0f), bm.M(48.0f));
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
        setHeaderTitle(ii6.M0(i, null));
        this.L.g1(0, 0);
    }

    @Override
    public final void W() {
        this.K.D0(0);
    }

    @Override
    public int getCurrentItemTop() {
        eg9 eg9Var = this.K;
        if (eg9Var.getChildCount() <= 0) {
            eg9Var.setTopGlowOffset(eg9Var.getPaddingTop());
            return Integer.MAX_VALUE;
        }
        View childAt = eg9Var.getChildAt(0);
        of9 of9Var = (of9) eg9Var.I(childAt);
        int top = childAt.getTop() - bm.M(36.0f);
        int M = bm.M(7.0f);
        if (top < bm.M(7.0f) || of9Var == null || of9Var.b() != 0) {
            top = M;
        }
        eg9Var.setTopGlowOffset(top);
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

    public void setDelegate(q44 q44Var) {
        this.J.setDelegate(q44Var);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
