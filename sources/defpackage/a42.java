package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
public final class a42 extends k12 {
    public final x24 n;
    public final l99 r;
    public final a66 s;
    public final HorizontalScrollView w;
    public final boolean x;

    public a42(s12 s12Var, Context context, kqb kqbVar, boolean z) {
        super(s12Var, kqbVar, context);
        this.x = z;
        this.f = true;
        e eVar = s12Var.Z1;
        boolean z2 = !z ? 1 : 0;
        x24 x24Var = new x24(eVar, z2, z, false, getContext(), true, null, null, false, kqbVar, false, true);
        this.n = x24Var;
        x24Var.x0 = false;
        x24Var.H(z2, z, false, false);
        x24Var.o2 = true;
        n04 n04Var = x24Var.y;
        if (n04Var != null) {
            n04Var.setVisibility(8);
        }
        x24Var.p2 = true;
        ImageView imageView = x24Var.E;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        x24Var.S2 = true;
        addView(x24Var, que.c(-1.0f, -1));
        HorizontalScrollView x = x24Var.x(z2 ? 1 : 0);
        this.w = x;
        l99 w = x24Var.w(z2 ? 1 : 0);
        this.r = w;
        w.j(new y(this, (byte) 20));
        this.s = (a66) w.getLayoutManager();
        x.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override
    public final void C(int r3, int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a42.C(int, int):void");
    }

    @Override
    public final void H(k12 k12Var) {
        int i;
        s12 s12Var = this.b;
        try {
            s12Var.U2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        x10 x10Var = s12Var.U2;
        if (this.x) {
            i = 2131745372;
        } else {
            i = 2131745378;
        }
        x10Var.setTitle(sc6.M0(i, null));
        this.s.g1(0, 0);
    }

    @Override
    public final void J() {
        this.r.B0(0);
    }

    @Override
    public int getCurrentItemTop() {
        l99 l99Var = this.r;
        if (l99Var.getChildCount() <= 0) {
            l99Var.setTopGlowOffset(l99Var.getPaddingTop());
            return Integer.MAX_VALUE;
        }
        View childAt = l99Var.getChildAt(0);
        v89 v89Var = (v89) l99Var.H(childAt);
        int top = childAt.getTop() - gl.M(36.0f);
        int M = gl.M(7.0f);
        if (top < gl.M(7.0f) || v89Var == null || v89Var.b() != 0) {
            top = M;
        }
        l99Var.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return gl.M(56.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.r.getPaddingTop();
    }

    @Override
    public final int j() {
        return 1;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.w.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    public void setDelegate(y14 y14Var) {
        this.n.setDelegate(y14Var);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.b.b.invalidate();
        invalidate();
    }
}
