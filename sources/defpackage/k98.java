package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class k98 extends q5a {
    public final n98 i2;
    public final h5a[] j2;
    public final o98 k2;

    public k98(o98 o98Var, e eVar, Context context, Integer num, int i, wue wueVar, int i2, int i3, n98 n98Var, h5a[] h5aVarArr) {
        super(eVar, context, true, num, i, true, wueVar, i2, i3);
        this.k2 = o98Var;
        this.i2 = n98Var;
        this.j2 = h5aVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, nxc nxcVar, Integer num) {
        long longValue;
        o98 o98Var = this.k2;
        if (nxcVar != null) {
            if (!o98Var.q0) {
                dnc dncVar = nxcVar.peer_color;
                if (dncVar instanceof gnc) {
                    o98Var.s = (gnc) dncVar;
                    o98Var.r = null;
                } else {
                    return;
                }
            } else {
                o98Var.s = null;
                o98Var.r = gg7.q0(nxcVar);
            }
            o98Var.M = null;
            o98Var.h = -1;
        } else {
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            o98Var.n = longValue;
            o98Var.r = null;
            o98Var.s = null;
            o98Var.M = null;
        }
        this.i2.b(true);
        o98Var.j(true);
        o98Var.i();
        o98Var.f(true);
        h5a h5aVar = this.j2[0];
        if (h5aVar != null) {
            o98Var.s0 = null;
            h5aVar.dismiss();
        }
    }
}
