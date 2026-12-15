package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class le9 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        gc7 gc7Var = (gc7) view;
        gc7Var.a((TLObject) zhcVar.H, zhcVar.A, true);
        gc7Var.setOnClickListener(zhcVar.E);
    }

    @Override
    public final boolean c(zhc zhcVar, zhc zhcVar2) {
        if (zhcVar.C == zhcVar2.C) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        gc7 gc7Var = new gc7(context);
        gc7Var.setBackground(vxb.K0(false));
        return gc7Var;
    }

    @Override
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        if (zhcVar.C == zhcVar2.C) {
            return true;
        }
        return false;
    }
}
