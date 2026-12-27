package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class jb2 extends h42 {
    public final w94 M;
    public final oo9 N;
    public final byte O;
    public final jt P;
    public int Q;

    public jb2(int i, t42 t42Var, krd krdVar, Context context) {
        super(t42Var, krdVar, context);
        this.O = i;
        w94 w94Var = new w94(context, krdVar);
        this.M = w94Var;
        w94Var.setText(qo6.M0(2131747749, null));
        w94Var.setOnTouchListener(null);
        w94Var.setTextSize(16);
        addView(w94Var, tzg.c(-2.0f, -1));
        w94Var.a(2131624106, 150, 150);
        TLRPC.Chat h0 = this.d.h0();
        if (i == 1) {
            w94Var.setText(yg2.L(7, h0));
        } else if (i == 3) {
            w94Var.setText(yg2.L(18, h0));
        } else if (i == 4) {
            w94Var.setText(yg2.L(19, h0));
        } else {
            w94Var.setText(yg2.L(22, h0));
        }
        w94Var.c();
        oo9 oo9Var = new oo9(context, krdVar);
        this.N = oo9Var;
        oo9Var.setSectionsType(2);
        oo9Var.setVerticalScrollBarEnabled(false);
        oo9Var.setLayoutManager(new xh6());
        oo9Var.setClipToPadding(false);
        jt jtVar = new jt(this, (byte) 4);
        this.P = jtVar;
        oo9Var.setAdapter(jtVar);
        oo9Var.setPadding(0, 0, 0, an.M(48.0f));
        oo9Var.setOnScrollListener(new x(this, (byte) 25));
        addView(oo9Var, tzg.c(-1.0f, -1));
        a(oo9Var);
    }

    @Override
    public final void L(int i, int i2) {
        int i3;
        t42 t42Var = this.d;
        int i4 = 0;
        int max = Math.max(0, i2 - t42Var.N0());
        if (this.Q != max) {
            this.Q = max;
            this.P.f();
        }
        if (t42Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        int M = i3 - an.M(52.0f);
        if (M >= 0) {
            i4 = M;
        }
        oo9 oo9Var = this.N;
        if (oo9Var.getPaddingTop() != i4) {
            oo9Var.setPadding(an.M(6.0f), i4, an.M(6.0f), an.M(48.0f));
        }
    }

    @Override
    public int getCurrentItemTop() {
        oo9 oo9Var = this.N;
        if (oo9Var.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        View childAt = oo9Var.getChildAt(0);
        yn9 yn9Var = (yn9) oo9Var.J(childAt);
        int top = childAt.getTop() - an.M(8.0f);
        if (top > 0 && yn9Var != null && yn9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || yn9Var == null || yn9Var.b() != 0) {
            top = i;
        }
        w94 w94Var = this.M;
        w94Var.setTranslationY(((((getMeasuredHeight() - top) - an.M(50.0f)) - w94Var.getMeasuredHeight()) / 2) + top);
        return an.M(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return an.M(4.0f) + getListTopPadding();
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
