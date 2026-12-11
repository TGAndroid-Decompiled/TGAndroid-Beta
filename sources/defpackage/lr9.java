package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
public final class lr9 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        mr9 mr9Var = (mr9) view;
        mr9Var.set((TL_iv.RichMessage) ggcVar.H);
        mr9Var.setTranslationLoading(ggcVar.e);
    }

    @Override
    public final boolean c(ggc ggcVar, ggc ggcVar2) {
        if (ggcVar.d == ggcVar2.d && ggcVar.H == ggcVar2.H && ggcVar.e == ggcVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        mr9 mr9Var = new mr9(i, ewbVar, context);
        mr9Var.setPadding(am.M(20.0f), 0, am.M(20.0f), am.M(16.0f));
        return mr9Var;
    }

    @Override
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        if (ggcVar.d == ggcVar2.d) {
            return true;
        }
        return false;
    }
}
