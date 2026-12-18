package defpackage;

import android.content.Context;
import android.view.View;
public final class qpb extends yqc {
    public static final int c = 0;
    public nu2 b;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void a(bn9 bn9Var, View view, zqc zqcVar) {
        boolean z;
        p0b p0bVar = (p0b) view;
        if (zqcVar != null && zqcVar.h) {
            z = true;
        } else {
            z = false;
        }
        p0bVar.l(z, false);
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        p0b p0bVar = (p0b) view;
        p0bVar.k(zqcVar.w, (ug7) zqcVar.H, false);
        p0bVar.j(zqcVar.e, false);
        p0bVar.l(zqcVar.h, false);
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        if (this.b == null) {
            this.b = new nu2(context, f6cVar);
        }
        p0b p0bVar = new p0b(context, this.b, i);
        p0bVar.A0 = true;
        p0bVar.h0 = true;
        return p0bVar;
    }

    @Override
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        if (zqcVar.r == zqcVar2.r && zqcVar.e == zqcVar2.e && zqcVar.C == zqcVar2.C) {
            return true;
        }
        return false;
    }
}
