package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class ml9 extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        ci7 ci7Var = (ci7) view;
        ci7Var.a((TLObject) zqcVar.H, zqcVar.A, true);
        ci7Var.setOnClickListener(zqcVar.E);
    }

    @Override
    public final boolean c(zqc zqcVar, zqc zqcVar2) {
        if (zqcVar.C == zqcVar2.C) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        ci7 ci7Var = new ci7(context);
        ci7Var.setBackground(j6c.K0(false));
        return ci7Var;
    }

    @Override
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        if (zqcVar.C == zqcVar2.C) {
            return true;
        }
        return false;
    }
}
