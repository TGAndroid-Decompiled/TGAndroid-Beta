package defpackage;

import android.content.Context;
import android.view.View;
public final class rrb extends gtc {
    public static final int c = 0;
    public qv2 b;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void a(uo9 uo9Var, View view, htc htcVar) {
        boolean z;
        d2b d2bVar = (d2b) view;
        if (htcVar != null && htcVar.h) {
            z = true;
        } else {
            z = false;
        }
        d2bVar.l(z, false);
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        d2b d2bVar = (d2b) view;
        d2bVar.k(htcVar.w, (fi7) htcVar.H, false);
        d2bVar.j(htcVar.e, false);
        d2bVar.l(htcVar.h, false);
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        if (this.b == null) {
            this.b = new qv2(context, h8cVar);
        }
        d2b d2bVar = new d2b(context, this.b, i);
        d2bVar.A0 = true;
        d2bVar.h0 = true;
        return d2bVar;
    }

    @Override
    public final boolean e(htc htcVar, htc htcVar2) {
        if (htcVar.r == htcVar2.r && htcVar.e == htcVar2.e && htcVar.C == htcVar2.C) {
            return true;
        }
        return false;
    }
}
