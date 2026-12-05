package defpackage;

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
public final class bc4 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        ec4 ec4Var;
        ic4 ic4Var = (ic4) view;
        ic4Var.b0 = z;
        if (fhcVar instanceof ec4) {
            ec4Var = (ec4) fhcVar;
        } else {
            ec4Var = null;
        }
        ic4Var.setHost(ec4Var);
        if (ic4Var.J0 != 0.0f) {
            ic4Var.J0 = 0.0f;
            ic4Var.invalidate();
        }
        ic4Var.setScrimHidden(false);
        ic4Var.x((e97) rfcVar.H, (ArrayList) rfcVar.I);
        ic4Var.invalidate();
    }

    @Override
    public final boolean c(rfc rfcVar, rfc rfcVar2) {
        if (rfcVar.H == rfcVar2.H && Objects.equals(rfcVar.I, rfcVar2.I) && rfcVar.j == rfcVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new ic4(i, hvbVar, context);
    }

    @Override
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        if (rfcVar.d == rfcVar2.d && rfcVar.C == rfcVar2.C) {
            return true;
        }
        return false;
    }
}
