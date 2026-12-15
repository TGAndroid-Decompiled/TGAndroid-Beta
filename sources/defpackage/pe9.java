package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class pe9 extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        lc7 lc7Var = (lc7) view;
        lc7Var.a((TLObject) iicVar.H, iicVar.A, true);
        lc7Var.setOnClickListener(iicVar.E);
    }

    @Override
    public final boolean c(iic iicVar, iic iicVar2) {
        if (iicVar.C == iicVar2.C) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        lc7 lc7Var = new lc7(context);
        lc7Var.setBackground(eyb.K0(false));
        return lc7Var;
    }

    @Override
    public final boolean e(iic iicVar, iic iicVar2) {
        if (iicVar.C == iicVar2.C) {
            return true;
        }
        return false;
    }
}
