package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class i92 extends j22 {
    public final g64 M;
    public final kf9 N;
    public final byte O;
    public final vs P;
    public int Q;

    public i92(int i, v22 v22Var, wie wieVar, Context context) {
        super(v22Var, wieVar, context);
        this.O = i;
        g64 g64Var = new g64(context, wieVar);
        this.M = g64Var;
        g64Var.setText(ki6.M0(2131747749, null));
        g64Var.setOnTouchListener(null);
        g64Var.setTextSize(16);
        addView(g64Var, nqh.c(-2.0f, -1));
        g64Var.a(2131624106, 150, 150);
        tub h0 = this.d.h0();
        if (i == 1) {
            g64Var.setText(pe2.L(7, h0));
        } else if (i == 3) {
            g64Var.setText(pe2.L(18, h0));
        } else if (i == 4) {
            g64Var.setText(pe2.L(19, h0));
        } else {
            g64Var.setText(pe2.L(22, h0));
        }
        g64Var.c();
        kf9 kf9Var = new kf9(context, wieVar);
        this.N = kf9Var;
        kf9Var.setSectionsType(2);
        kf9Var.setVerticalScrollBarEnabled(false);
        kf9Var.setLayoutManager(new tb6());
        kf9Var.setClipToPadding(false);
        vs vsVar = new vs(this, (byte) 4);
        this.P = vsVar;
        kf9Var.setAdapter(vsVar);
        kf9Var.setPadding(0, 0, 0, nm.M(48.0f));
        kf9Var.setOnScrollListener(new x(this, (byte) 25));
        addView(kf9Var, nqh.c(-1.0f, -1));
        a(kf9Var);
    }

    @Override
    public final void M(int i, int i2) {
        int i3;
        v22 v22Var = this.d;
        int i4 = 0;
        int max = Math.max(0, i2 - v22Var.N0());
        if (this.Q != max) {
            this.Q = max;
            this.P.f();
        }
        if (v22Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        int M = i3 - nm.M(52.0f);
        if (M >= 0) {
            i4 = M;
        }
        kf9 kf9Var = this.N;
        if (kf9Var.getPaddingTop() != i4) {
            kf9Var.setPadding(nm.M(6.0f), i4, nm.M(6.0f), nm.M(48.0f));
        }
    }

    @Override
    public int getCurrentItemTop() {
        kf9 kf9Var = this.N;
        if (kf9Var.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        View childAt = kf9Var.getChildAt(0);
        ue9 ue9Var = (ue9) kf9Var.J(childAt);
        int top = childAt.getTop() - nm.M(8.0f);
        if (top > 0 && ue9Var != null && ue9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || ue9Var == null || ue9Var.b() != 0) {
            top = i;
        }
        g64 g64Var = this.M;
        g64Var.setTranslationY(((((getMeasuredHeight() - top) - nm.M(50.0f)) - g64Var.getMeasuredHeight()) / 2) + top);
        return nm.M(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return nm.M(4.0f) + getListTopPadding();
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
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }
}
