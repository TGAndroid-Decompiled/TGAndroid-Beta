package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class fa9 extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        i97 i97Var = (i97) view;
        i97Var.a((TLObject) hdcVar.H, hdcVar.A, true);
        i97Var.setOnClickListener(hdcVar.E);
    }

    @Override
    public final boolean c(hdc hdcVar, hdc hdcVar2) {
        if (hdcVar.C == hdcVar2.C) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        i97 i97Var = new i97(context);
        i97Var.setBackground(etb.L0(false));
        return i97Var;
    }

    @Override
    public final boolean e(hdc hdcVar, hdc hdcVar2) {
        if (hdcVar.C == hdcVar2.C) {
            return true;
        }
        return false;
    }
}
