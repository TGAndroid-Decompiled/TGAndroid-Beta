package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
public final class sr9 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        tr9 tr9Var = (tr9) view;
        tr9Var.set((TL_iv.RichMessage) sgcVar.H);
        tr9Var.setTranslationLoading(sgcVar.e);
    }

    @Override
    public final boolean c(sgc sgcVar, sgc sgcVar2) {
        if (sgcVar.d == sgcVar2.d && sgcVar.H == sgcVar2.H && sgcVar.e == sgcVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        tr9 tr9Var = new tr9(i, iwbVar, context);
        tr9Var.setPadding(bm.M(20.0f), 0, bm.M(20.0f), bm.M(16.0f));
        return tr9Var;
    }

    @Override
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        if (sgcVar.d == sgcVar2.d) {
            return true;
        }
        return false;
    }
}
