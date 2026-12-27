package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
public final class t2a extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        TL_iv.RichText richText;
        u2a u2aVar = (u2a) view;
        jn0 jn0Var = (jn0) lceVar.H;
        s2a s2aVar = (s2a) lceVar.I;
        ix9 ix9Var = u2aVar.r;
        u2aVar.a = jn0Var;
        u2aVar.s = s2aVar;
        u2aVar.f(an.M(16.0f), an.M(1.0f), an.M(16.0f), an.M(8.0f));
        u2aVar.c(jn0Var);
        if (s2aVar != null) {
            richText = (TL_iv.RichText) ((bz9) s2aVar).a.x3.get(Long.valueOf(jn0Var.t));
        } else {
            richText = null;
        }
        if (!String.valueOf(ix9Var.getText()).equals(r3a.l(richText))) {
            ix9Var.setTextSilently(p24.m(r3a.r(richText, null, true), ix9Var.getPaint().getFontMetricsInt(), false, null, 0));
            ix9Var.f();
        }
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new u2a(context, krdVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
