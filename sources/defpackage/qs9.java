package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
public final class qs9 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        rs9 rs9Var = (rs9) view;
        rs9Var.set((TL_iv.RichMessage) zhcVar.H);
        rs9Var.setTranslationLoading(zhcVar.e);
    }

    @Override
    public final boolean c(zhc zhcVar, zhc zhcVar2) {
        if (zhcVar.d == zhcVar2.d && zhcVar.H == zhcVar2.H && zhcVar.e == zhcVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        rs9 rs9Var = new rs9(i, rxbVar, context);
        rs9Var.setPadding(bm.M(20.0f), 0, bm.M(20.0f), bm.M(16.0f));
        return rs9Var;
    }

    @Override
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        if (zhcVar.d == zhcVar2.d) {
            return true;
        }
        return false;
    }
}
