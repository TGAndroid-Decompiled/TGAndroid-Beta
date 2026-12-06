package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class p92 extends p22 {
    public final j54 J;
    public final ce9 K;
    public final byte L;
    public final bs M;
    public int N;

    public p92(int i, b32 b32Var, nvb nvbVar, Context context) {
        super(b32Var, nvbVar, context);
        this.L = i;
        j54 j54Var = new j54(context, nvbVar);
        this.J = j54Var;
        j54Var.setText(fg6.M0(2131747859, null));
        j54Var.setOnTouchListener(null);
        j54Var.setTextSize(16);
        addView(j54Var, n0f.c(-2.0f, -1));
        j54Var.a(2131624089, 150, 150);
        TLRPC.Chat h0 = this.d.h0();
        if (i == 1) {
            j54Var.setText(se2.L(7, h0));
        } else if (i == 3) {
            j54Var.setText(se2.L(18, h0));
        } else if (i == 4) {
            j54Var.setText(se2.L(19, h0));
        } else {
            j54Var.setText(se2.L(22, h0));
        }
        j54Var.c();
        ce9 ce9Var = new ce9(context, nvbVar);
        this.K = ce9Var;
        ce9Var.setSectionsType(2);
        ce9Var.setVerticalScrollBarEnabled(false);
        ce9Var.setLayoutManager(new l96());
        ce9Var.setClipToPadding(false);
        bs bsVar = new bs(this, (byte) 4);
        this.M = bsVar;
        ce9Var.setAdapter(bsVar);
        ce9Var.setPadding(0, 0, 0, ul.M(48.0f));
        ce9Var.setOnScrollListener(new y(this, (byte) 24));
        addView(ce9Var, n0f.c(-1.0f, -1));
        a(ce9Var);
    }

    @Override
    public final void N(int i, int i2) {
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
        int M = i3 - ul.M(52.0f);
        if (M >= 0) {
            i4 = M;
        }
        ce9 ce9Var = this.K;
        if (ce9Var.getPaddingTop() != i4) {
            ce9Var.setPadding(ul.M(6.0f), i4, ul.M(6.0f), ul.M(48.0f));
        }
    }

    @Override
    public int getCurrentItemTop() {
        ce9 ce9Var = this.K;
        if (ce9Var.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        View childAt = ce9Var.getChildAt(0);
        md9 md9Var = (md9) ce9Var.H(childAt);
        int top = childAt.getTop() - ul.M(8.0f);
        if (top > 0 && md9Var != null && md9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || md9Var == null || md9Var.b() != 0) {
            top = i;
        }
        j54 j54Var = this.J;
        j54Var.setTranslationY(((((getMeasuredHeight() - top) - ul.M(50.0f)) - j54Var.getMeasuredHeight()) / 2) + top);
        return ul.M(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return ul.M(4.0f) + getListTopPadding();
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
