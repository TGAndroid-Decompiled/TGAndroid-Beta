package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
public final class qm9 extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        rm9 rm9Var = (rm9) view;
        rm9Var.set((TL_iv.RichMessage) ebcVar.H);
        rm9Var.setTranslationLoading(ebcVar.e);
    }

    @Override
    public final boolean c(ebc ebcVar, ebc ebcVar2) {
        if (ebcVar.d == ebcVar2.d && ebcVar.H == ebcVar2.H && ebcVar.e == ebcVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        rm9 rm9Var = new rm9(i, wqbVar, context);
        rm9Var.setPadding(hm.L(20.0f), 0, hm.L(20.0f), hm.L(16.0f));
        return rm9Var;
    }

    @Override
    public final boolean e(ebc ebcVar, ebc ebcVar2) {
        if (ebcVar.d == ebcVar2.d) {
            return true;
        }
        return false;
    }
}
