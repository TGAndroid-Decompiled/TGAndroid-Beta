package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
public final class us9 extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        vs9 vs9Var = (vs9) view;
        vs9Var.set((TL_iv.RichMessage) iicVar.H);
        vs9Var.setTranslationLoading(iicVar.e);
    }

    @Override
    public final boolean c(iic iicVar, iic iicVar2) {
        if (iicVar.d == iicVar2.d && iicVar.H == iicVar2.H && iicVar.e == iicVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        vs9 vs9Var = new vs9(i, aybVar, context);
        vs9Var.setPadding(bm.M(20.0f), 0, bm.M(20.0f), bm.M(16.0f));
        return vs9Var;
    }

    @Override
    public final boolean e(iic iicVar, iic iicVar2) {
        if (iicVar.d == iicVar2.d) {
            return true;
        }
        return false;
    }
}
