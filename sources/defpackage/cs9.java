package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
public final class cs9 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        TL_iv.RichText richText;
        ds9 ds9Var = (ds9) view;
        kl0 kl0Var = (kl0) rfcVar.H;
        bs9 bs9Var = (bs9) rfcVar.I;
        tm9 tm9Var = ds9Var.r;
        ds9Var.a = kl0Var;
        ds9Var.s = bs9Var;
        ds9Var.f(pl.M(16.0f), pl.M(1.0f), pl.M(16.0f), pl.M(8.0f));
        ds9Var.c(kl0Var);
        if (bs9Var != null) {
            richText = (TL_iv.RichText) ((ko9) bs9Var).a.u3.get(Long.valueOf(kl0Var.t));
        } else {
            richText = null;
        }
        if (!String.valueOf(tm9Var.getText()).equals(bt9.l(richText))) {
            tm9Var.setTextSilently(ux3.m(bt9.r(richText, null, true), tm9Var.getPaint().getFontMetricsInt(), false, null, 0));
            tm9Var.f();
        }
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new ds9(context, hvbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
