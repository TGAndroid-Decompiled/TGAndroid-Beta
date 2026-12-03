package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
public final class hp9 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        ip9 ip9Var = (ip9) view;
        ip9Var.set((TL_iv.RichMessage) becVar.H);
        ip9Var.setTranslationLoading(becVar.e);
    }

    @Override
    public final boolean c(bec becVar, bec becVar2) {
        if (becVar.d == becVar2.d && becVar.H == becVar2.H && becVar.e == becVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        ip9 ip9Var = new ip9(i, rtbVar, context);
        ip9Var.setPadding(ol.M(20.0f), 0, ol.M(20.0f), ol.M(16.0f));
        return ip9Var;
    }

    @Override
    public final boolean e(bec becVar, bec becVar2) {
        if (becVar.d == becVar2.d) {
            return true;
        }
        return false;
    }
}
