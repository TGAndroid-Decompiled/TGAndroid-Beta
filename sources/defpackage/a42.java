package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
public final class a42 extends k12 {
    public final a34 n;
    public final ra9 r;
    public final e76 s;
    public final HorizontalScrollView w;
    public final boolean x;

    public a42(s12 s12Var, Context context, trb trbVar, boolean z) {
        super(s12Var, trbVar, context);
        this.x = z;
        this.f = true;
        e eVar = s12Var.Z1;
        boolean z2 = !z ? 1 : 0;
        a34 a34Var = new a34(eVar, z2, z, false, getContext(), true, null, null, false, trbVar, false, true);
        this.n = a34Var;
        a34Var.x0 = false;
        a34Var.H(z2, z, false, false);
        a34Var.o2 = true;
        q04 q04Var = a34Var.y;
        if (q04Var != null) {
            q04Var.setVisibility(8);
        }
        a34Var.p2 = true;
        ImageView imageView = a34Var.E;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        a34Var.S2 = true;
        addView(a34Var, rwe.c(-1.0f, -1));
        HorizontalScrollView w = a34Var.w(z2 ? 1 : 0);
        this.w = w;
        ra9 v = a34Var.v(z2 ? 1 : 0);
        this.r = v;
        v.j(new y(this, (byte) 20));
        this.s = (e76) v.getLayoutManager();
        w.setTranslationY(Math.max(0, getCurrentItemTop()));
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
        x10Var.setTitle(xd6.M0(i, null));
        this.s.g1(0, 0);
    }

    @Override
    public final void J() {
        this.r.B0(0);
    }

    @Override
    public int getCurrentItemTop() {
        ra9 ra9Var = this.r;
        if (ra9Var.getChildCount() <= 0) {
            ra9Var.setTopGlowOffset(ra9Var.getPaddingTop());
            return Integer.MAX_VALUE;
        }
        View childAt = ra9Var.getChildAt(0);
        ba9 ba9Var = (ba9) ra9Var.H(childAt);
        int top = childAt.getTop() - hl.M(36.0f);
        int M = hl.M(7.0f);
        if (top < hl.M(7.0f) || ba9Var == null || ba9Var.b() != 0) {
            top = M;
        }
        ra9Var.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return hl.M(56.0f) + getListTopPadding();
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

    public void setDelegate(b24 b24Var) {
        this.n.setDelegate(b24Var);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.b.b.invalidate();
        invalidate();
    }
}
