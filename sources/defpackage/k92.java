package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class k92 extends k22 {
    public final f54 J;
    public final td9 K;
    public final byte L;
    public final wr M;
    public int N;

    public k92(int i, w22 w22Var, hvb hvbVar, Context context) {
        super(w22Var, hvbVar, context);
        this.L = i;
        f54 f54Var = new f54(context, hvbVar);
        this.J = f54Var;
        f54Var.setText(ag6.M0(2131747858, null));
        f54Var.setOnTouchListener(null);
        f54Var.setTextSize(16);
        addView(f54Var, j0f.c(-2.0f, -1));
        f54Var.a(2131624088, 150, 150);
        TLRPC.Chat h0 = this.d.h0();
        if (i == 1) {
            f54Var.setText(ne2.L(7, h0));
        } else if (i == 3) {
            f54Var.setText(ne2.L(18, h0));
        } else if (i == 4) {
            f54Var.setText(ne2.L(19, h0));
        } else {
            f54Var.setText(ne2.L(22, h0));
        }
        f54Var.c();
        td9 td9Var = new td9(context, hvbVar);
        this.K = td9Var;
        td9Var.setSectionsType(2);
        td9Var.setVerticalScrollBarEnabled(false);
        td9Var.setLayoutManager(new g96());
        td9Var.setClipToPadding(false);
        wr wrVar = new wr(this, (byte) 4);
        this.M = wrVar;
        td9Var.setAdapter(wrVar);
        td9Var.setPadding(0, 0, 0, pl.M(48.0f));
        td9Var.setOnScrollListener(new y(this, (byte) 24));
        addView(td9Var, j0f.c(-1.0f, -1));
        a(td9Var);
    }

    @Override
    public final void N(int i, int i2) {
        int i3;
        w22 w22Var = this.d;
        int i4 = 0;
        int max = Math.max(0, i2 - w22Var.N0());
        if (this.N != max) {
            this.N = max;
            this.M.f();
        }
        if (w22Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        int M = i3 - pl.M(52.0f);
        if (M >= 0) {
            i4 = M;
        }
        td9 td9Var = this.K;
        if (td9Var.getPaddingTop() != i4) {
            td9Var.setPadding(pl.M(6.0f), i4, pl.M(6.0f), pl.M(48.0f));
        }
    }

    @Override
    public int getCurrentItemTop() {
        td9 td9Var = this.K;
        if (td9Var.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        View childAt = td9Var.getChildAt(0);
        dd9 dd9Var = (dd9) td9Var.H(childAt);
        int top = childAt.getTop() - pl.M(8.0f);
        if (top > 0 && dd9Var != null && dd9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || dd9Var == null || dd9Var.b() != 0) {
            top = i;
        }
        f54 f54Var = this.J;
        f54Var.setTranslationY(((((getMeasuredHeight() - top) - pl.M(50.0f)) - f54Var.getMeasuredHeight()) / 2) + top);
        return pl.M(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return pl.M(4.0f) + getListTopPadding();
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
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }
}
