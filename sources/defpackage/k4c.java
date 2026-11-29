package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class k4c extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        boolean z2;
        l4c l4cVar = (l4c) view;
        boolean z3 = false;
        if (ebcVar.s) {
            l4cVar.e();
        } else {
            Object obj = ebcVar.H;
            if (obj == null) {
                if (ebcVar.C == -2) {
                    l4cVar.b(ebcVar.r, ebcVar.e);
                } else {
                    if ((ebcVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    l4cVar.c(z2, ebcVar.r, ebcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (!ebcVar.J) {
                    l4cVar.f((TLRPC.TL_forumTopic) obj, ebcVar.e);
                } else {
                    l4cVar.a(ebcVar.y, (TLRPC.TL_forumTopic) obj, ebcVar.e);
                }
            }
        }
        if (sccVar != null && sccVar.k3 && l4cVar.F) {
            z3 = true;
        }
        l4cVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new l4c(i, wqbVar, context);
    }
}
