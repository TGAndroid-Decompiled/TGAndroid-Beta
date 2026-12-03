package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
public final class ip9 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        jp9 jp9Var = (jp9) view;
        jp9Var.set((TL_iv.RichMessage) cecVar.H);
        jp9Var.setTranslationLoading(cecVar.e);
    }

    @Override
    public final boolean c(cec cecVar, cec cecVar2) {
        if (cecVar.d == cecVar2.d && cecVar.H == cecVar2.H && cecVar.e == cecVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        jp9 jp9Var = new jp9(i, stbVar, context);
        jp9Var.setPadding(pl.M(20.0f), 0, pl.M(20.0f), pl.M(16.0f));
        return jp9Var;
    }

    @Override
    public final boolean e(cec cecVar, cec cecVar2) {
        if (cecVar.d == cecVar2.d) {
            return true;
        }
        return false;
    }
}
