package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
public final class no9 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        oo9 oo9Var = (oo9) view;
        oo9Var.set((TL_iv.RichMessage) cdcVar.H);
        oo9Var.setTranslationLoading(cdcVar.e);
    }

    @Override
    public final boolean c(cdc cdcVar, cdc cdcVar2) {
        if (cdcVar.d == cdcVar2.d && cdcVar.H == cdcVar2.H && cdcVar.e == cdcVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        oo9 oo9Var = new oo9(i, vsbVar, context);
        oo9Var.setPadding(gl.M(20.0f), 0, gl.M(20.0f), gl.M(16.0f));
        return oo9Var;
    }

    @Override
    public final boolean e(cdc cdcVar, cdc cdcVar2) {
        if (cdcVar.d == cdcVar2.d) {
            return true;
        }
        return false;
    }
}
