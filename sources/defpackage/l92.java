package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class l92 extends l22 {
    public final f54 J;
    public final mc9 K;
    public final byte L;
    public final wr M;
    public int N;

    public l92(int i, x22 x22Var, stb stbVar, Context context) {
        super(x22Var, stbVar, context);
        this.L = i;
        f54 f54Var = new f54(context, stbVar);
        this.J = f54Var;
        f54Var.setText(qf6.M0(2131747898, null));
        f54Var.setOnTouchListener(null);
        f54Var.setTextSize(16);
        addView(f54Var, sye.c(-2.0f, -1));
        f54Var.a(2131624088, 150, 150);
        TLRPC.Chat h0 = this.d.h0();
        if (i == 1) {
            f54Var.setText(oe2.L(7, h0));
        } else if (i == 3) {
            f54Var.setText(oe2.L(18, h0));
        } else if (i == 4) {
            f54Var.setText(oe2.L(19, h0));
        } else {
            f54Var.setText(oe2.L(22, h0));
        }
        f54Var.c();
        mc9 mc9Var = new mc9(context, stbVar);
        this.K = mc9Var;
        mc9Var.setSectionsType(2);
        mc9Var.setVerticalScrollBarEnabled(false);
        mc9Var.setLayoutManager(new w86());
        mc9Var.setClipToPadding(false);
        wr wrVar = new wr(this, (byte) 4);
        this.M = wrVar;
        mc9Var.setAdapter(wrVar);
        mc9Var.setPadding(0, 0, 0, pl.M(48.0f));
        mc9Var.setOnScrollListener(new y(this, (byte) 24));
        addView(mc9Var, sye.c(-1.0f, -1));
        a(mc9Var);
    }

    @Override
    public final void N(int i, int i2) {
        int i3;
        x22 x22Var = this.d;
        int i4 = 0;
        int max = Math.max(0, i2 - x22Var.N0());
        if (this.N != max) {
            this.N = max;
            this.M.f();
        }
        if (x22Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        int M = i3 - pl.M(52.0f);
        if (M >= 0) {
            i4 = M;
        }
        mc9 mc9Var = this.K;
        if (mc9Var.getPaddingTop() != i4) {
            mc9Var.setPadding(pl.M(6.0f), i4, pl.M(6.0f), pl.M(48.0f));
        }
    }

    @Override
    public int getCurrentItemTop() {
        mc9 mc9Var = this.K;
        if (mc9Var.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        View childAt = mc9Var.getChildAt(0);
        wb9 wb9Var = (wb9) mc9Var.H(childAt);
        int top = childAt.getTop() - pl.M(8.0f);
        if (top > 0 && wb9Var != null && wb9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || wb9Var == null || wb9Var.b() != 0) {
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
