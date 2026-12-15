package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
public final class gu9 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        TL_iv.RichText richText;
        hu9 hu9Var = (hu9) view;
        wl0 wl0Var = (wl0) zhcVar.H;
        fu9 fu9Var = (fu9) zhcVar.I;
        vo9 vo9Var = hu9Var.r;
        hu9Var.a = wl0Var;
        hu9Var.s = fu9Var;
        hu9Var.f(bm.M(16.0f), bm.M(1.0f), bm.M(16.0f), bm.M(8.0f));
        hu9Var.c(wl0Var);
        if (fu9Var != null) {
            richText = (TL_iv.RichText) ((nq9) fu9Var).a.v3.get(Long.valueOf(wl0Var.t));
        } else {
            richText = null;
        }
        if (!String.valueOf(vo9Var.getText()).equals(ev9.l(richText))) {
            vo9Var.setTextSilently(oy3.m(ev9.r(richText, null, true), vo9Var.getPaint().getFontMetricsInt(), false, null, 0));
            vo9Var.f();
        }
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new hu9(context, rxbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
