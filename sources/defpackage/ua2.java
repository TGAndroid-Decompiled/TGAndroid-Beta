package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ua2 extends r32 {
    public final v84 M;
    public final bn9 N;
    public final byte O;
    public final ks P;
    public int Q;

    public ua2(int i, d42 d42Var, f6c f6cVar, Context context) {
        super(d42Var, f6cVar, context);
        this.O = i;
        v84 v84Var = new v84(context, f6cVar);
        this.M = v84Var;
        v84Var.setText(on6.M0(2131747790, null));
        v84Var.setOnTouchListener(null);
        v84Var.setTextSize(16);
        addView(v84Var, zdf.c(-2.0f, -1));
        v84Var.a(2131624105, 150, 150);
        TLRPC.Chat g0 = this.d.g0();
        if (i == 1) {
            v84Var.setText(dg2.L(7, g0));
        } else if (i == 3) {
            v84Var.setText(dg2.L(18, g0));
        } else if (i == 4) {
            v84Var.setText(dg2.L(19, g0));
        } else {
            v84Var.setText(dg2.L(22, g0));
        }
        v84Var.c();
        bn9 bn9Var = new bn9(context, f6cVar);
        this.N = bn9Var;
        bn9Var.setSectionsType(2);
        bn9Var.setVerticalScrollBarEnabled(false);
        bn9Var.setLayoutManager(new ug6());
        bn9Var.setClipToPadding(false);
        ks ksVar = new ks(this, (byte) 4);
        this.P = ksVar;
        bn9Var.setAdapter(ksVar);
        bn9Var.setPadding(0, 0, 0, cm.M(48.0f));
        bn9Var.setOnScrollListener(new x(this, (byte) 24));
        addView(bn9Var, zdf.c(-1.0f, -1));
        a(bn9Var);
    }

    @Override
    public final void M(int i, int i2) {
        int i3;
        d42 d42Var = this.d;
        int i4 = 0;
        int max = Math.max(0, i2 - d42Var.N0());
        if (this.Q != max) {
            this.Q = max;
            this.P.f();
        }
        if (d42Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        int M = i3 - cm.M(52.0f);
        if (M >= 0) {
            i4 = M;
        }
        bn9 bn9Var = this.N;
        if (bn9Var.getPaddingTop() != i4) {
            bn9Var.setPadding(cm.M(6.0f), i4, cm.M(6.0f), cm.M(48.0f));
        }
    }

    @Override
    public int getCurrentItemTop() {
        bn9 bn9Var = this.N;
        if (bn9Var.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        View childAt = bn9Var.getChildAt(0);
        lm9 lm9Var = (lm9) bn9Var.J(childAt);
        int top = childAt.getTop() - cm.M(8.0f);
        if (top > 0 && lm9Var != null && lm9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || lm9Var == null || lm9Var.b() != 0) {
            top = i;
        }
        v84 v84Var = this.M;
        v84Var.setTranslationY(((((getMeasuredHeight() - top) - cm.M(50.0f)) - v84Var.getMeasuredHeight()) / 2) + top);
        return cm.M(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return cm.M(4.0f) + getListTopPadding();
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
