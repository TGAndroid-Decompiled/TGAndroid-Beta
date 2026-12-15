package defpackage;

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
public final class vc4 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        yc4 yc4Var;
        cd4 cd4Var = (cd4) view;
        cd4Var.b0 = z;
        if (pjcVar instanceof yc4) {
            yc4Var = (yc4) pjcVar;
        } else {
            yc4Var = null;
        }
        cd4Var.setHost(yc4Var);
        if (cd4Var.J0 != 0.0f) {
            cd4Var.J0 = 0.0f;
            cd4Var.invalidate();
        }
        cd4Var.setScrimHidden(false);
        cd4Var.x((xa7) zhcVar.H, (ArrayList) zhcVar.I);
        cd4Var.invalidate();
    }

    @Override
    public final boolean c(zhc zhcVar, zhc zhcVar2) {
        if (zhcVar.H == zhcVar2.H && Objects.equals(zhcVar.I, zhcVar2.I) && zhcVar.j == zhcVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new cd4(i, rxbVar, context);
    }

    @Override
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        if (zhcVar.d == zhcVar2.d && zhcVar.C == zhcVar2.C) {
            return true;
        }
        return false;
    }
}
