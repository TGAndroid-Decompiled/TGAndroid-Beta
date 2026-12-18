package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
public final class k1a extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        TL_iv.RichText richText;
        l1a l1aVar = (l1a) view;
        mm0 mm0Var = (mm0) zqcVar.H;
        j1a j1aVar = (j1a) zqcVar.I;
        yv9 yv9Var = l1aVar.r;
        l1aVar.a = mm0Var;
        l1aVar.s = j1aVar;
        l1aVar.f(cm.M(16.0f), cm.M(1.0f), cm.M(16.0f), cm.M(8.0f));
        l1aVar.c(mm0Var);
        if (j1aVar != null) {
            richText = (TL_iv.RichText) ((qx9) j1aVar).a.y3.get(Long.valueOf(mm0Var.t));
        } else {
            richText = null;
        }
        if (!String.valueOf(yv9Var.getText()).equals(i2a.l(richText))) {
            yv9Var.setTextSilently(m14.m(i2a.r(richText, null, true), yv9Var.getPaint().getFontMetricsInt(), false, null, 0));
            yv9Var.f();
        }
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new l1a(context, f6cVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
