package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
public final class ju9 extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        TL_iv.RichText richText;
        ku9 ku9Var = (ku9) view;
        wl0 wl0Var = (wl0) gicVar.H;
        iu9 iu9Var = (iu9) gicVar.I;
        yo9 yo9Var = ku9Var.r;
        ku9Var.a = wl0Var;
        ku9Var.s = iu9Var;
        ku9Var.f(bm.M(16.0f), bm.M(1.0f), bm.M(16.0f), bm.M(8.0f));
        ku9Var.c(wl0Var);
        if (iu9Var != null) {
            richText = (TL_iv.RichText) ((qq9) iu9Var).a.v3.get(Long.valueOf(wl0Var.t));
        } else {
            richText = null;
        }
        if (!String.valueOf(yo9Var.getText()).equals(hv9.l(richText))) {
            yo9Var.setTextSilently(qy3.m(hv9.r(richText, null, true), yo9Var.getPaint().getFontMetricsInt(), false, null, 0));
            yo9Var.f();
        }
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new ku9(context, yxbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
