package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
public final class mt9 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        TL_iv.RichText richText;
        nt9 nt9Var = (nt9) view;
        nm0 nm0Var = (nm0) d3fVar.H;
        lt9 lt9Var = (lt9) d3fVar.I;
        do9 do9Var = nt9Var.r;
        nt9Var.a = nm0Var;
        nt9Var.s = lt9Var;
        nt9Var.f(nm.M(16.0f), nm.M(1.0f), nm.M(16.0f), nm.M(8.0f));
        nt9Var.c(nm0Var);
        if (lt9Var != null) {
            richText = (TL_iv.RichText) ((tp9) lt9Var).a.x3.get(Long.valueOf(nm0Var.t));
        } else {
            richText = null;
        }
        if (!String.valueOf(do9Var.getText()).equals(ju9.l(richText))) {
            do9Var.setTextSilently(nz3.m(ju9.r(richText, null, true), do9Var.getPaint().getFontMetricsInt(), false, null, 0));
            do9Var.f();
        }
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new nt9(context, wieVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
