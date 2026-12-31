package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class p0 extends q5a {
    public final h5a[] i2;
    public final r0 j2;

    public p0(r0 r0Var, Context context, Integer num, wue wueVar, h5a[] h5aVarArr) {
        super(null, context, true, num, 15, wueVar);
        this.j2 = r0Var;
        this.i2 = h5aVarArr;
    }

    @Override
    public final boolean E(nxc nxcVar) {
        if (nxcVar != null && l0b.v(this.j2.a, false).k(nxcVar.id) != null && gg7.g1().getInt("statusgiftpage", 0) < 2) {
            return false;
        }
        return true;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, nxc nxcVar, Integer num) {
        r0 r0Var = this.j2;
        r0Var.b2 = l;
        r0Var.W0();
        r0Var.V0();
        h5a h5aVar = this.i2[0];
        if (h5aVar != null) {
            r0Var.c2 = null;
            h5aVar.dismiss();
        }
    }
}
