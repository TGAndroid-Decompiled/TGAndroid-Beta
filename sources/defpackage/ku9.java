package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
public final class ku9 extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        TL_iv.RichText richText;
        lu9 lu9Var = (lu9) view;
        wl0 wl0Var = (wl0) iicVar.H;
        ju9 ju9Var = (ju9) iicVar.I;
        zo9 zo9Var = lu9Var.r;
        lu9Var.a = wl0Var;
        lu9Var.s = ju9Var;
        lu9Var.f(bm.M(16.0f), bm.M(1.0f), bm.M(16.0f), bm.M(8.0f));
        lu9Var.c(wl0Var);
        if (ju9Var != null) {
            richText = (TL_iv.RichText) ((rq9) ju9Var).a.v3.get(Long.valueOf(wl0Var.t));
        } else {
            richText = null;
        }
        if (!String.valueOf(zo9Var.getText()).equals(iv9.l(richText))) {
            zo9Var.setTextSilently(ry3.m(iv9.r(richText, null, true), zo9Var.getPaint().getFontMetricsInt(), false, null, 0));
            zo9Var.f();
        }
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new lu9(context, aybVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
