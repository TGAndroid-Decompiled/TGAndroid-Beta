package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class j92 extends k22 {
    public final h64 M;
    public final ch9 N;
    public final byte O;
    public final vs P;
    public int Q;

    public j92(int i, w22 w22Var, ule uleVar, Context context) {
        super(w22Var, uleVar, context);
        this.O = i;
        h64 h64Var = new h64(context, uleVar);
        this.M = h64Var;
        h64Var.setText(fj6.M0(2131747716, null));
        h64Var.setOnTouchListener(null);
        h64Var.setTextSize(16);
        addView(h64Var, euh.c(-2.0f, -1));
        h64Var.a(2131624106, 150, 150);
        bxb h0 = this.d.h0();
        if (i == 1) {
            h64Var.setText(qe2.L(7, h0));
        } else if (i == 3) {
            h64Var.setText(qe2.L(18, h0));
        } else if (i == 4) {
            h64Var.setText(qe2.L(19, h0));
        } else {
            h64Var.setText(qe2.L(22, h0));
        }
        h64Var.c();
        ch9 ch9Var = new ch9(context, uleVar);
        this.N = ch9Var;
        ch9Var.setSectionsType(2);
        ch9Var.setVerticalScrollBarEnabled(false);
        ch9Var.setLayoutManager(new xb6());
        ch9Var.setClipToPadding(false);
        vs vsVar = new vs(this, (byte) 4);
        this.P = vsVar;
        ch9Var.setAdapter(vsVar);
        ch9Var.setPadding(0, 0, 0, nm.M(48.0f));
        ch9Var.setOnScrollListener(new x(this, (byte) 25));
        addView(ch9Var, euh.c(-1.0f, -1));
        a(ch9Var);
    }

    @Override
    public final void M(int i, int i2) {
        int i3;
        w22 w22Var = this.d;
        int i4 = 0;
        int max = Math.max(0, i2 - w22Var.N0());
        if (this.Q != max) {
            this.Q = max;
            this.P.f();
        }
        if (w22Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        int M = i3 - nm.M(52.0f);
        if (M >= 0) {
            i4 = M;
        }
        ch9 ch9Var = this.N;
        if (ch9Var.getPaddingTop() != i4) {
            ch9Var.setPadding(nm.M(6.0f), i4, nm.M(6.0f), nm.M(48.0f));
        }
    }

    @Override
    public int getCurrentItemTop() {
        ch9 ch9Var = this.N;
        if (ch9Var.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        View childAt = ch9Var.getChildAt(0);
        mg9 mg9Var = (mg9) ch9Var.J(childAt);
        int top = childAt.getTop() - nm.M(8.0f);
        if (top > 0 && mg9Var != null && mg9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || mg9Var == null || mg9Var.b() != 0) {
            top = i;
        }
        h64 h64Var = this.M;
        h64Var.setTranslationY(((((getMeasuredHeight() - top) - nm.M(50.0f)) - h64Var.getMeasuredHeight()) / 2) + top);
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
