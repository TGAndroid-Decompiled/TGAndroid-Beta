package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class eec extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        boolean z2;
        int i;
        fec fecVar = (fec) view;
        boolean z3 = false;
        if (ykcVar.s) {
            fecVar.f();
        } else {
            Object obj = ykcVar.H;
            if (obj == null) {
                if (ykcVar.d == -2) {
                    fecVar.c();
                } else {
                    if ((ykcVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    fecVar.d(z2, ykcVar.r, ykcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z4 = ykcVar.J;
                long j = ykcVar.y;
                if (!z4) {
                    fecVar.g(j, (TLRPC.TL_forumTopic) obj, ykcVar.e);
                } else {
                    fecVar.b(j, (TLRPC.TL_forumTopic) obj, ykcVar.e);
                }
            }
        }
        if (q7e.a(ykcVar.z, 8)) {
            i = bm.M(10.0f);
        } else {
            i = 0;
        }
        fecVar.M = i;
        if (pmcVar != null && pmcVar.k3 && fecVar.s) {
            z3 = true;
        }
        fecVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new fec(i, k0cVar, context);
    }
}
