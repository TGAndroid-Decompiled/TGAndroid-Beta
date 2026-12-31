package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class c82 extends g12 {
    public final j44 M;
    public final rb9 N;
    public final byte O;
    public final xs P;
    public int Q;

    public c82(int i, s12 s12Var, wue wueVar, Context context) {
        super(s12Var, wueVar, context);
        this.O = i;
        j44 j44Var = new j44(context, wueVar);
        this.M = j44Var;
        j44Var.setText(rf6.M0(2131747716, null));
        j44Var.setOnTouchListener(null);
        j44Var.setTextSize(16);
        addView(j44Var, g2i.c(-2.0f, -1));
        j44Var.a(2131624106, 150, 150);
        iqb g0 = this.d.g0();
        if (i == 1) {
            j44Var.setText(gd2.L(7, g0));
        } else if (i == 3) {
            j44Var.setText(gd2.L(18, g0));
        } else if (i == 4) {
            j44Var.setText(gd2.L(19, g0));
        } else {
            j44Var.setText(gd2.L(22, g0));
        }
        j44Var.c();
        rb9 rb9Var = new rb9(context, wueVar);
        this.N = rb9Var;
        rb9Var.setSectionsType(2);
        rb9Var.setVerticalScrollBarEnabled(false);
        rb9Var.setLayoutManager(new l86());
        rb9Var.setClipToPadding(false);
        xs xsVar = new xs(this, (byte) 5);
        this.P = xsVar;
        rb9Var.setAdapter(xsVar);
        rb9Var.setPadding(0, 0, 0, pm.M(48.0f));
        rb9Var.setOnScrollListener(new x(this, (byte) 25));
        addView(rb9Var, g2i.c(-1.0f, -1));
        a(rb9Var);
    }

    @Override
    public final void L(int i, int i2) {
        int i3;
        s12 s12Var = this.d;
        int i4 = 0;
        int max = Math.max(0, i2 - s12Var.N0());
        if (this.Q != max) {
            this.Q = max;
            this.P.f();
        }
        if (s12Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        int M = i3 - pm.M(52.0f);
        if (M >= 0) {
            i4 = M;
        }
        rb9 rb9Var = this.N;
        if (rb9Var.getPaddingTop() != i4) {
            rb9Var.setPadding(pm.M(6.0f), i4, pm.M(6.0f), pm.M(48.0f));
        }
    }

    @Override
    public int getCurrentItemTop() {
        rb9 rb9Var = this.N;
        if (rb9Var.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        View childAt = rb9Var.getChildAt(0);
        bb9 bb9Var = (bb9) rb9Var.J(childAt);
        int top = childAt.getTop() - pm.M(8.0f);
        if (top > 0 && bb9Var != null && bb9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || bb9Var == null || bb9Var.b() != 0) {
            top = i;
        }
        j44 j44Var = this.M;
        j44Var.setTranslationY(((((getMeasuredHeight() - top) - pm.M(50.0f)) - j44Var.getMeasuredHeight()) / 2) + top);
        return pm.M(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return pm.M(4.0f) + getListTopPadding();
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
