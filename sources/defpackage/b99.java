package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class b99 extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        i87 i87Var = (i87) view;
        i87Var.a((TLObject) accVar.H, accVar.A, true);
        i87Var.setOnClickListener(accVar.E);
    }

    @Override
    public final boolean c(acc accVar, acc accVar2) {
        if (accVar.C == accVar2.C) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        i87 i87Var = new i87(context);
        i87Var.setBackground(xrb.L0(false));
        return i87Var;
    }

    @Override
    public final boolean e(acc accVar, acc accVar2) {
        if (accVar.C == accVar2.C) {
            return true;
        }
        return false;
    }
}
