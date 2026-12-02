package defpackage;

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
public final class hb4 extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        jb4 jb4Var;
        mb4 mb4Var = (mb4) view;
        mb4Var.R = z;
        if (vecVar instanceof jb4) {
            jb4Var = (jb4) vecVar;
        } else {
            jb4Var = null;
        }
        mb4Var.setHost(jb4Var);
        if (mb4Var.k0 != 0.0f) {
            mb4Var.k0 = 0.0f;
            mb4Var.invalidate();
        }
        mb4Var.setScrimHidden(false);
        mb4Var.r((z77) hdcVar.H, (ArrayList) hdcVar.I);
        mb4Var.invalidate();
    }

    @Override
    public final boolean c(hdc hdcVar, hdc hdcVar2) {
        if (hdcVar.H == hdcVar2.H && Objects.equals(hdcVar.I, hdcVar2.I) && hdcVar.j == hdcVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new mb4(i, atbVar, context);
    }

    @Override
    public final boolean e(hdc hdcVar, hdc hdcVar2) {
        if (hdcVar.d == hdcVar2.d && hdcVar.C == hdcVar2.C) {
            return true;
        }
        return false;
    }
}
