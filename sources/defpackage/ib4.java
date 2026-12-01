package defpackage;

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
public final class ib4 extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        kb4 kb4Var;
        nb4 nb4Var = (nb4) view;
        nb4Var.Q = z;
        if (tecVar instanceof kb4) {
            kb4Var = (kb4) tecVar;
        } else {
            kb4Var = null;
        }
        nb4Var.setHost(kb4Var);
        if (nb4Var.h0 != 0.0f) {
            nb4Var.h0 = 0.0f;
            nb4Var.invalidate();
        }
        nb4Var.setScrimHidden(false);
        nb4Var.o((a87) fdcVar.H, (ArrayList) fdcVar.I);
        nb4Var.invalidate();
    }

    @Override
    public final boolean c(fdc fdcVar, fdc fdcVar2) {
        if (fdcVar.H == fdcVar2.H && Objects.equals(fdcVar.I, fdcVar2.I) && fdcVar.j == fdcVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new nb4(i, ysbVar, context);
    }

    @Override
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        if (fdcVar.d == fdcVar2.d && fdcVar.C == fdcVar2.C) {
            return true;
        }
        return false;
    }
}
