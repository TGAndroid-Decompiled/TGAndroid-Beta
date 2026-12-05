package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class ec9 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        na7 na7Var = (na7) view;
        na7Var.a((TLObject) rfcVar.H, rfcVar.A, true);
        na7Var.setOnClickListener(rfcVar.E);
    }

    @Override
    public final boolean c(rfc rfcVar, rfc rfcVar2) {
        if (rfcVar.C == rfcVar2.C) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        na7 na7Var = new na7(context);
        na7Var.setBackground(lvb.L0(false));
        return na7Var;
    }

    @Override
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        if (rfcVar.C == rfcVar2.C) {
            return true;
        }
        return false;
    }
}
