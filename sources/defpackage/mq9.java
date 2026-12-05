package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
public final class mq9 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        nq9 nq9Var = (nq9) view;
        nq9Var.set((TL_iv.RichMessage) rfcVar.H);
        nq9Var.setTranslationLoading(rfcVar.e);
    }

    @Override
    public final boolean c(rfc rfcVar, rfc rfcVar2) {
        if (rfcVar.d == rfcVar2.d && rfcVar.H == rfcVar2.H && rfcVar.e == rfcVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        nq9 nq9Var = new nq9(i, hvbVar, context);
        nq9Var.setPadding(pl.M(20.0f), 0, pl.M(20.0f), pl.M(16.0f));
        return nq9Var;
    }

    @Override
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        if (rfcVar.d == rfcVar2.d) {
            return true;
        }
        return false;
    }
}
