package defpackage;

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
public final class mg4 extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        pg4 pg4Var;
        tg4 tg4Var = (tg4) view;
        tg4Var.e0 = z;
        if (qscVar instanceof pg4) {
            pg4Var = (pg4) qscVar;
        } else {
            pg4Var = null;
        }
        tg4Var.setHost(pg4Var);
        if (tg4Var.M0 != 0.0f) {
            tg4Var.M0 = 0.0f;
            tg4Var.invalidate();
        }
        tg4Var.setScrimHidden(false);
        tg4Var.x((ug7) zqcVar.H, (ArrayList) zqcVar.I);
        tg4Var.invalidate();
    }

    @Override
    public final boolean c(zqc zqcVar, zqc zqcVar2) {
        if (zqcVar.H == zqcVar2.H && Objects.equals(zqcVar.I, zqcVar2.I) && zqcVar.j == zqcVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new tg4(i, f6cVar, context);
    }

    @Override
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        if (zqcVar.d == zqcVar2.d && zqcVar.C == zqcVar2.C) {
            return true;
        }
        return false;
    }
}
