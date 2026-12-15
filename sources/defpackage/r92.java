package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class r92 extends p22 {
    public final b64 J;
    public final dg9 K;
    public final byte L;
    public final js M;
    public int N;

    public r92(int i, b32 b32Var, yxb yxbVar, Context context) {
        super(b32Var, yxbVar, context);
        this.L = i;
        b64 b64Var = new b64(context, yxbVar);
        this.J = b64Var;
        b64Var.setText(hi6.M0(2131747826, null));
        b64Var.setOnTouchListener(null);
        b64Var.setTextSize(16);
        addView(b64Var, h3f.c(-2.0f, -1));
        b64Var.a(2131624089, 150, 150);
        TLRPC.Chat h0 = this.d.h0();
        if (i == 1) {
            b64Var.setText(bf2.L(7, h0));
        } else if (i == 3) {
            b64Var.setText(bf2.L(18, h0));
        } else if (i == 4) {
            b64Var.setText(bf2.L(19, h0));
        } else {
            b64Var.setText(bf2.L(22, h0));
        }
        b64Var.c();
        dg9 dg9Var = new dg9(context, yxbVar);
        this.K = dg9Var;
        dg9Var.setSectionsType(2);
        dg9Var.setVerticalScrollBarEnabled(false);
        dg9Var.setLayoutManager(new nb6());
        dg9Var.setClipToPadding(false);
        js jsVar = new js(this, (byte) 4);
        this.M = jsVar;
        dg9Var.setAdapter(jsVar);
        dg9Var.setPadding(0, 0, 0, bm.M(48.0f));
        dg9Var.setOnScrollListener(new y(this, (byte) 24));
        addView(dg9Var, h3f.c(-1.0f, -1));
        a(dg9Var);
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
        dg9 dg9Var = this.K;
        if (dg9Var.getPaddingTop() != i4) {
            dg9Var.setPadding(bm.M(6.0f), i4, bm.M(6.0f), bm.M(48.0f));
        }
    }

    @Override
    public int getCurrentItemTop() {
        dg9 dg9Var = this.K;
        if (dg9Var.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        View childAt = dg9Var.getChildAt(0);
        nf9 nf9Var = (nf9) dg9Var.I(childAt);
        int top = childAt.getTop() - bm.M(8.0f);
        if (top > 0 && nf9Var != null && nf9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || nf9Var == null || nf9Var.b() != 0) {
            top = i;
        }
        b64 b64Var = this.J;
        b64Var.setTranslationY(((((getMeasuredHeight() - top) - bm.M(50.0f)) - b64Var.getMeasuredHeight()) / 2) + top);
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
