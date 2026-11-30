package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class d82 extends k12 {
    public final n34 n;
    public final ra9 r;
    public final byte s;
    public final jr w;
    public int x;

    public d82(int i, s12 s12Var, trb trbVar, Context context) {
        super(s12Var, trbVar, context);
        this.s = i;
        n34 n34Var = new n34(context, trbVar);
        this.n = n34Var;
        n34Var.setText(xd6.M0(2131747903, null));
        n34Var.setOnTouchListener(null);
        n34Var.setTextSize(16);
        addView(n34Var, rwe.c(-2.0f, -1));
        n34Var.a(2131624088, 150, 150);
        TLRPC.Chat T0 = this.b.T0();
        if (i == 1) {
            n34Var.setText(gd2.L(7, T0));
        } else if (i == 3) {
            n34Var.setText(gd2.L(18, T0));
        } else if (i == 4) {
            n34Var.setText(gd2.L(19, T0));
        } else {
            n34Var.setText(gd2.L(22, T0));
        }
        n34Var.c();
        ra9 ra9Var = new ra9(context, trbVar);
        this.r = ra9Var;
        ra9Var.setSectionsType(2);
        ra9Var.setVerticalScrollBarEnabled(false);
        ra9Var.setLayoutManager(new e76());
        ra9Var.setClipToPadding(false);
        jr jrVar = new jr(this, (byte) 4);
        this.w = jrVar;
        ra9Var.setAdapter(jrVar);
        ra9Var.setPadding(0, 0, 0, hl.M(48.0f));
        ra9Var.setOnScrollListener(new y(this, (byte) 23));
        addView(ra9Var, rwe.c(-1.0f, -1));
    }

    @Override
    public final void C(int r3, int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d82.C(int, int):void");
    }

    @Override
    public int getCurrentItemTop() {
        ra9 ra9Var = this.r;
        if (ra9Var.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        View childAt = ra9Var.getChildAt(0);
        ba9 ba9Var = (ba9) ra9Var.H(childAt);
        int top = childAt.getTop() - hl.M(8.0f);
        if (top > 0 && ba9Var != null && ba9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || ba9Var == null || ba9Var.b() != 0) {
            top = i;
        }
        n34 n34Var = this.n;
        n34Var.setTranslationY(((((getMeasuredHeight() - top) - hl.M(50.0f)) - n34Var.getMeasuredHeight()) / 2) + top);
        return hl.M(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return hl.M(4.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.r.getPaddingTop();
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.b.b.invalidate();
    }
}
