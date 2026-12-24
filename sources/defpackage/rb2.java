package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class rb2 extends o42 {
    public final ca4 M;
    public final uo9 N;
    public final byte O;
    public final lt P;
    public int Q;

    public rb2(int i, a52 a52Var, h8c h8cVar, Context context) {
        super(a52Var, h8cVar, context);
        this.O = i;
        ca4 ca4Var = new ca4(context, h8cVar);
        this.M = ca4Var;
        ca4Var.setText(xo6.M0(2131747746, null));
        ca4Var.setOnTouchListener(null);
        ca4Var.setTextSize(16);
        addView(ca4Var, mgf.c(-2.0f, -1));
        ca4Var.a(2131624106, 150, 150);
        TLRPC.Chat g0 = this.d.g0();
        if (i == 1) {
            ca4Var.setText(hh2.L(7, g0));
        } else if (i == 3) {
            ca4Var.setText(hh2.L(18, g0));
        } else if (i == 4) {
            ca4Var.setText(hh2.L(19, g0));
        } else {
            ca4Var.setText(hh2.L(22, g0));
        }
        ca4Var.c();
        uo9 uo9Var = new uo9(context, h8cVar);
        this.N = uo9Var;
        uo9Var.setSectionsType(2);
        uo9Var.setVerticalScrollBarEnabled(false);
        uo9Var.setLayoutManager(new di6());
        uo9Var.setClipToPadding(false);
        lt ltVar = new lt(this, (byte) 4);
        this.P = ltVar;
        uo9Var.setAdapter(ltVar);
        uo9Var.setPadding(0, 0, 0, cn.M(48.0f));
        uo9Var.setOnScrollListener(new x(this, (byte) 25));
        addView(uo9Var, mgf.c(-1.0f, -1));
        a(uo9Var);
    }

    @Override
    public final void M(int i, int i2) {
        int i3;
        a52 a52Var = this.d;
        int i4 = 0;
        int max = Math.max(0, i2 - a52Var.N0());
        if (this.Q != max) {
            this.Q = max;
            this.P.f();
        }
        if (a52Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        int M = i3 - cn.M(52.0f);
        if (M >= 0) {
            i4 = M;
        }
        uo9 uo9Var = this.N;
        if (uo9Var.getPaddingTop() != i4) {
            uo9Var.setPadding(cn.M(6.0f), i4, cn.M(6.0f), cn.M(48.0f));
        }
    }

    @Override
    public int getCurrentItemTop() {
        uo9 uo9Var = this.N;
        if (uo9Var.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        View childAt = uo9Var.getChildAt(0);
        eo9 eo9Var = (eo9) uo9Var.J(childAt);
        int top = childAt.getTop() - cn.M(8.0f);
        if (top > 0 && eo9Var != null && eo9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || eo9Var == null || eo9Var.b() != 0) {
            top = i;
        }
        ca4 ca4Var = this.M;
        ca4Var.setTranslationY(((((getMeasuredHeight() - top) - cn.M(50.0f)) - ca4Var.getMeasuredHeight()) / 2) + top);
        return cn.M(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return cn.M(4.0f) + getListTopPadding();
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
