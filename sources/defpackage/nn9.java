package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
public final class nn9 extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        on9 on9Var = (on9) view;
        on9Var.set((TL_iv.RichMessage) accVar.H);
        on9Var.setTranslationLoading(accVar.e);
    }

    @Override
    public final boolean c(acc accVar, acc accVar2) {
        if (accVar.d == accVar2.d && accVar.H == accVar2.H && accVar.e == accVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        on9 on9Var = new on9(i, trbVar, context);
        on9Var.setPadding(hl.M(20.0f), 0, hl.M(20.0f), hl.M(16.0f));
        return on9Var;
    }

    @Override
    public final boolean e(acc accVar, acc accVar2) {
        if (accVar.d == accVar2.d) {
            return true;
        }
        return false;
    }
}
