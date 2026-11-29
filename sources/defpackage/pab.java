package defpackage;

import android.content.Context;
import android.view.View;
public final class pab extends dbc {
    public static final int c = 0;
    public je4 b;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void a(u99 u99Var, View view, ebc ebcVar) {
        boolean z;
        dma dmaVar = (dma) view;
        if (ebcVar != null && ebcVar.h) {
            z = true;
        } else {
            z = false;
        }
        dmaVar.l(z, false);
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        dma dmaVar = (dma) view;
        dmaVar.k(ebcVar.w, (s67) ebcVar.H, false);
        dmaVar.i(ebcVar.e, false);
        dmaVar.l(ebcVar.h, false);
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        if (this.b == null) {
            this.b = new je4(context, wqbVar);
        }
        dma dmaVar = new dma(context, this.b, i);
        dmaVar.x0 = true;
        dmaVar.e0 = true;
        return dmaVar;
    }

    @Override
    public final boolean e(ebc ebcVar, ebc ebcVar2) {
        if (ebcVar.r == ebcVar2.r && ebcVar.e == ebcVar2.e && ebcVar.C == ebcVar2.C) {
            return true;
        }
        return false;
    }
}
