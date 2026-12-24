package defpackage;

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
public final class qh4 extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        th4 th4Var;
        xh4 xh4Var = (xh4) view;
        xh4Var.f0 = z;
        if (yucVar instanceof th4) {
            th4Var = (th4) yucVar;
        } else {
            th4Var = null;
        }
        xh4Var.setHost(th4Var);
        if (xh4Var.N0 != 0.0f) {
            xh4Var.N0 = 0.0f;
            xh4Var.invalidate();
        }
        xh4Var.setScrimHidden(false);
        xh4Var.x((fi7) htcVar.H, (ArrayList) htcVar.I);
        xh4Var.invalidate();
    }

    @Override
    public final boolean c(htc htcVar, htc htcVar2) {
        if (htcVar.H == htcVar2.H && Objects.equals(htcVar.I, htcVar2.I) && htcVar.j == htcVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new xh4(i, h8cVar, context);
    }

    @Override
    public final boolean e(htc htcVar, htc htcVar2) {
        if (htcVar.d == htcVar2.d && htcVar.C == htcVar2.C) {
            return true;
        }
        return false;
    }
}
