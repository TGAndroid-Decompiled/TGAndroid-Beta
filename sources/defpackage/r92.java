package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class r92 extends p22 {
    public final z54 J;
    public final ag9 K;
    public final byte L;
    public final js M;
    public int N;

    public r92(int i, b32 b32Var, rxb rxbVar, Context context) {
        super(b32Var, rxbVar, context);
        this.L = i;
        z54 z54Var = new z54(context, rxbVar);
        this.J = z54Var;
        z54Var.setText(fi6.M0(2131747826, null));
        z54Var.setOnTouchListener(null);
        z54Var.setTextSize(16);
        addView(z54Var, x2f.c(-2.0f, -1));
        z54Var.a(2131624089, 150, 150);
        TLRPC.Chat h0 = this.d.h0();
        if (i == 1) {
            z54Var.setText(bf2.L(7, h0));
        } else if (i == 3) {
            z54Var.setText(bf2.L(18, h0));
        } else if (i == 4) {
            z54Var.setText(bf2.L(19, h0));
        } else {
            z54Var.setText(bf2.L(22, h0));
        }
        z54Var.c();
        ag9 ag9Var = new ag9(context, rxbVar);
        this.K = ag9Var;
        ag9Var.setSectionsType(2);
        ag9Var.setVerticalScrollBarEnabled(false);
        ag9Var.setLayoutManager(new lb6());
        ag9Var.setClipToPadding(false);
        js jsVar = new js(this, (byte) 4);
        this.M = jsVar;
        ag9Var.setAdapter(jsVar);
        ag9Var.setPadding(0, 0, 0, bm.M(48.0f));
        ag9Var.setOnScrollListener(new y(this, (byte) 24));
        addView(ag9Var, x2f.c(-1.0f, -1));
        a(ag9Var);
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
        ag9 ag9Var = this.K;
        if (ag9Var.getPaddingTop() != i4) {
            ag9Var.setPadding(bm.M(6.0f), i4, bm.M(6.0f), bm.M(48.0f));
        }
    }

    @Override
    public int getCurrentItemTop() {
        ag9 ag9Var = this.K;
        if (ag9Var.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        View childAt = ag9Var.getChildAt(0);
        kf9 kf9Var = (kf9) ag9Var.I(childAt);
        int top = childAt.getTop() - bm.M(8.0f);
        if (top > 0 && kf9Var != null && kf9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || kf9Var == null || kf9Var.b() != 0) {
            top = i;
        }
        z54 z54Var = this.J;
        z54Var.setTranslationY(((((getMeasuredHeight() - top) - bm.M(50.0f)) - z54Var.getMeasuredHeight()) / 2) + top);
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
