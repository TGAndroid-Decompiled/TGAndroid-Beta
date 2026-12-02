package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class k92 extends k22 {
    public final e54 J;
    public final mc9 K;
    public final byte L;
    public final vr M;
    public int N;

    public k92(int i, w22 w22Var, stb stbVar, Context context) {
        super(w22Var, stbVar, context);
        this.L = i;
        e54 e54Var = new e54(context, stbVar);
        this.J = e54Var;
        e54Var.setText(pf6.M0(2131747898, null));
        e54Var.setOnTouchListener(null);
        e54Var.setTextSize(16);
        addView(e54Var, tye.c(-2.0f, -1));
        e54Var.a(2131624088, 150, 150);
        TLRPC.Chat h0 = this.d.h0();
        if (i == 1) {
            e54Var.setText(ne2.L(7, h0));
        } else if (i == 3) {
            e54Var.setText(ne2.L(18, h0));
        } else if (i == 4) {
            e54Var.setText(ne2.L(19, h0));
        } else {
            e54Var.setText(ne2.L(22, h0));
        }
        e54Var.c();
        mc9 mc9Var = new mc9(context, stbVar);
        this.K = mc9Var;
        mc9Var.setSectionsType(2);
        mc9Var.setVerticalScrollBarEnabled(false);
        mc9Var.setLayoutManager(new v86());
        mc9Var.setClipToPadding(false);
        vr vrVar = new vr(this, (byte) 4);
        this.M = vrVar;
        mc9Var.setAdapter(vrVar);
        mc9Var.setPadding(0, 0, 0, ol.M(48.0f));
        mc9Var.setOnScrollListener(new y(this, (byte) 24));
        addView(mc9Var, tye.c(-1.0f, -1));
        a(mc9Var);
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
        int M = i3 - ol.M(52.0f);
        if (M >= 0) {
            i4 = M;
        }
        mc9 mc9Var = this.K;
        if (mc9Var.getPaddingTop() != i4) {
            mc9Var.setPadding(ol.M(6.0f), i4, ol.M(6.0f), ol.M(48.0f));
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
        int top = childAt.getTop() - ol.M(8.0f);
        if (top > 0 && wb9Var != null && wb9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || wb9Var == null || wb9Var.b() != 0) {
            top = i;
        }
        e54 e54Var = this.J;
        e54Var.setTranslationY(((((getMeasuredHeight() - top) - ol.M(50.0f)) - e54Var.getMeasuredHeight()) / 2) + top);
        return ol.M(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return ol.M(4.0f) + getListTopPadding();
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
