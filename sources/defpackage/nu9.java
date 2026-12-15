package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
public final class nu9 extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        TL_iv.RichText richText;
        ou9 ou9Var = (ou9) view;
        wl0 wl0Var = (wl0) kicVar.H;
        mu9 mu9Var = (mu9) kicVar.I;
        bp9 bp9Var = ou9Var.r;
        ou9Var.a = wl0Var;
        ou9Var.s = mu9Var;
        ou9Var.f(bm.M(16.0f), bm.M(1.0f), bm.M(16.0f), bm.M(8.0f));
        ou9Var.c(wl0Var);
        if (mu9Var != null) {
            richText = (TL_iv.RichText) ((tq9) mu9Var).a.v3.get(Long.valueOf(wl0Var.t));
        } else {
            richText = null;
        }
        if (!String.valueOf(bp9Var.getText()).equals(lv9.l(richText))) {
            bp9Var.setTextSilently(ry3.m(lv9.r(richText, null, true), bp9Var.getPaint().getFontMetricsInt(), false, null, 0));
            bp9Var.f();
        }
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new ou9(context, cybVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
