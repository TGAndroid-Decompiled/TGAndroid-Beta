package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class r92 extends p22 {
    public final c64 J;
    public final eg9 K;
    public final byte L;
    public final js M;
    public int N;

    public r92(int i, b32 b32Var, ayb aybVar, Context context) {
        super(b32Var, aybVar, context);
        this.L = i;
        c64 c64Var = new c64(context, aybVar);
        this.J = c64Var;
        c64Var.setText(ii6.M0(2131747826, null));
        c64Var.setOnTouchListener(null);
        c64Var.setTextSize(16);
        addView(c64Var, j3f.c(-2.0f, -1));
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
        eg9 eg9Var = new eg9(context, aybVar);
        this.K = eg9Var;
        eg9Var.setSectionsType(2);
        eg9Var.setVerticalScrollBarEnabled(false);
        eg9Var.setLayoutManager(new ob6());
        eg9Var.setClipToPadding(false);
        js jsVar = new js(this, (byte) 4);
        this.M = jsVar;
        eg9Var.setAdapter(jsVar);
        eg9Var.setPadding(0, 0, 0, bm.M(48.0f));
        eg9Var.setOnScrollListener(new y(this, (byte) 24));
        addView(eg9Var, j3f.c(-1.0f, -1));
        a(eg9Var);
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
        eg9 eg9Var = this.K;
        if (eg9Var.getPaddingTop() != i4) {
            eg9Var.setPadding(bm.M(6.0f), i4, bm.M(6.0f), bm.M(48.0f));
        }
    }

    @Override
    public int getCurrentItemTop() {
        eg9 eg9Var = this.K;
        if (eg9Var.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        View childAt = eg9Var.getChildAt(0);
        of9 of9Var = (of9) eg9Var.I(childAt);
        int top = childAt.getTop() - bm.M(8.0f);
        if (top > 0 && of9Var != null && of9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || of9Var == null || of9Var.b() != 0) {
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
