package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class pb2 extends m42 {
    public final aa4 M;
    public final un9 N;
    public final byte O;
    public final lt P;
    public int Q;

    public pb2(int i, y42 y42Var, z6c z6cVar, Context context) {
        super(y42Var, z6cVar, context);
        this.O = i;
        aa4 aa4Var = new aa4(context, z6cVar);
        this.M = aa4Var;
        aa4Var.setText(uo6.M0(2131747749, null));
        aa4Var.setOnTouchListener(null);
        aa4Var.setTextSize(16);
        addView(aa4Var, eff.c(-2.0f, -1));
        aa4Var.a(2131624106, 150, 150);
        TLRPC.Chat g0 = this.d.g0();
        if (i == 1) {
            aa4Var.setText(fh2.L(7, g0));
        } else if (i == 3) {
            aa4Var.setText(fh2.L(18, g0));
        } else if (i == 4) {
            aa4Var.setText(fh2.L(19, g0));
        } else {
            aa4Var.setText(fh2.L(22, g0));
        }
        aa4Var.c();
        un9 un9Var = new un9(context, z6cVar);
        this.N = un9Var;
        un9Var.setSectionsType(2);
        un9Var.setVerticalScrollBarEnabled(false);
        un9Var.setLayoutManager(new bi6());
        un9Var.setClipToPadding(false);
        lt ltVar = new lt(this, (byte) 4);
        this.P = ltVar;
        un9Var.setAdapter(ltVar);
        un9Var.setPadding(0, 0, 0, cn.M(48.0f));
        un9Var.setOnScrollListener(new x(this, (byte) 25));
        addView(un9Var, eff.c(-1.0f, -1));
        a(un9Var);
    }

    @Override
    public final void M(int i, int i2) {
        int i3;
        y42 y42Var = this.d;
        int i4 = 0;
        int max = Math.max(0, i2 - y42Var.N0());
        if (this.Q != max) {
            this.Q = max;
            this.P.f();
        }
        if (y42Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        int M = i3 - cn.M(52.0f);
        if (M >= 0) {
            i4 = M;
        }
        un9 un9Var = this.N;
        if (un9Var.getPaddingTop() != i4) {
            un9Var.setPadding(cn.M(6.0f), i4, cn.M(6.0f), cn.M(48.0f));
        }
    }

    @Override
    public int getCurrentItemTop() {
        un9 un9Var = this.N;
        if (un9Var.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        View childAt = un9Var.getChildAt(0);
        en9 en9Var = (en9) un9Var.J(childAt);
        int top = childAt.getTop() - cn.M(8.0f);
        if (top > 0 && en9Var != null && en9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || en9Var == null || en9Var.b() != 0) {
            top = i;
        }
        aa4 aa4Var = this.M;
        aa4Var.setTranslationY(((((getMeasuredHeight() - top) - cn.M(50.0f)) - aa4Var.getMeasuredHeight()) / 2) + top);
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
