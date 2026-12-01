package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class ea9 extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        j97 j97Var = (j97) view;
        j97Var.a((TLObject) fdcVar.H, fdcVar.A, true);
        j97Var.setOnClickListener(fdcVar.E);
    }

    @Override
    public final boolean c(fdc fdcVar, fdc fdcVar2) {
        if (fdcVar.C == fdcVar2.C) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        j97 j97Var = new j97(context);
        j97Var.setBackground(ctb.L0(false));
        return j97Var;
    }

    @Override
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        if (fdcVar.C == fdcVar2.C) {
            return true;
        }
        return false;
    }
}
