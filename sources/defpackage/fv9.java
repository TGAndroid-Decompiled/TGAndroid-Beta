package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
public final class fv9 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        TL_iv.RichText richText;
        gv9 gv9Var = (gv9) view;
        nm0 nm0Var = (nm0) v6fVar.H;
        ev9 ev9Var = (ev9) v6fVar.I;
        wp9 wp9Var = gv9Var.r;
        gv9Var.a = nm0Var;
        gv9Var.s = ev9Var;
        gv9Var.f(nm.M(16.0f), nm.M(1.0f), nm.M(16.0f), nm.M(8.0f));
        gv9Var.c(nm0Var);
        if (ev9Var != null) {
            richText = (TL_iv.RichText) ((mr9) ev9Var).a.x3.get(Long.valueOf(nm0Var.t));
        } else {
            richText = null;
        }
        if (!String.valueOf(wp9Var.getText()).equals(dw9.l(richText))) {
            wp9Var.setTextSilently(oz3.m(dw9.r(richText, null, true), wp9Var.getPaint().getFontMetricsInt(), false, null, 0));
            wp9Var.f();
        }
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new gv9(context, uleVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
