package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class r92 extends p22 {
    public final c64 J;
    public final gg9 K;
    public final byte L;
    public final js M;
    public int N;

    public r92(int i, b32 b32Var, cyb cybVar, Context context) {
        super(b32Var, cybVar, context);
        this.L = i;
        c64 c64Var = new c64(context, cybVar);
        this.J = c64Var;
        c64Var.setText(ki6.M0(2131747826, null));
        c64Var.setOnTouchListener(null);
        c64Var.setTextSize(16);
        addView(c64Var, l3f.c(-2.0f, -1));
        c64Var.a(2131624089, 150, 150);
        TLRPC.Chat h0 = this.d.h0();
        if (i == 1) {
            c64Var.setText(bf2.L(7, h0));
        } else if (i == 3) {
            c64Var.setText(bf2.L(18, h0));
        } else if (i == 4) {
            c64Var.setText(bf2.L(19, h0));
        } else {
            c64Var.setText(bf2.L(22, h0));
        }
        c64Var.c();
        gg9 gg9Var = new gg9(context, cybVar);
        this.K = gg9Var;
        gg9Var.setSectionsType(2);
        gg9Var.setVerticalScrollBarEnabled(false);
        gg9Var.setLayoutManager(new qb6());
        gg9Var.setClipToPadding(false);
        js jsVar = new js(this, (byte) 4);
        this.M = jsVar;
        gg9Var.setAdapter(jsVar);
        gg9Var.setPadding(0, 0, 0, bm.M(48.0f));
        gg9Var.setOnScrollListener(new y(this, (byte) 24));
        addView(gg9Var, l3f.c(-1.0f, -1));
        a(gg9Var);
    }

    @Override
    public final void O(int i, int i2) {
        int i3;
        b32 b32Var = this.d;
        int i4 = 0;
        int max = Math.max(0, i2 - b32Var.N0());
        if (this.N != max) {
            this.N = max;
            this.M.f();
        }
        if (b32Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        int M = i3 - bm.M(52.0f);
        if (M >= 0) {
            i4 = M;
        }
        gg9 gg9Var = this.K;
        if (gg9Var.getPaddingTop() != i4) {
            gg9Var.setPadding(bm.M(6.0f), i4, bm.M(6.0f), bm.M(48.0f));
        }
    }

    @Override
    public int getCurrentItemTop() {
        gg9 gg9Var = this.K;
        if (gg9Var.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        View childAt = gg9Var.getChildAt(0);
        qf9 qf9Var = (qf9) gg9Var.I(childAt);
        int top = childAt.getTop() - bm.M(8.0f);
        if (top > 0 && qf9Var != null && qf9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || qf9Var == null || qf9Var.b() != 0) {
            top = i;
        }
        c64 c64Var = this.J;
        c64Var.setTranslationY(((((getMeasuredHeight() - top) - bm.M(50.0f)) - c64Var.getMeasuredHeight()) / 2) + top);
        return bm.M(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return bm.M(4.0f) + getListTopPadding();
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
