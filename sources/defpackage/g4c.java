package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class g4c extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        boolean z2;
        int i;
        h4c h4cVar = (h4c) view;
        boolean z3 = false;
        if (ebcVar.s) {
            h4cVar.f();
        } else {
            Object obj = ebcVar.H;
            if (obj == null) {
                if (ebcVar.d == -2) {
                    h4cVar.c();
                } else {
                    if ((ebcVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    h4cVar.d(z2, ebcVar.r, ebcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z4 = ebcVar.J;
                long j = ebcVar.y;
                if (!z4) {
                    h4cVar.g(j, (TLRPC.TL_forumTopic) obj, ebcVar.e);
                } else {
                    h4cVar.b(j, (TLRPC.TL_forumTopic) obj, ebcVar.e);
                }
            }
        }
        if (nwd.a(ebcVar.z, 8)) {
            i = hm.L(10.0f);
        } else {
            i = 0;
        }
        h4cVar.M = i;
        if (sccVar != null && sccVar.k3 && h4cVar.s) {
            z3 = true;
        }
        h4cVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new h4c(i, wqbVar, context);
    }
}
