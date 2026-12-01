package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class f6c extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        boolean z2;
        int i;
        g6c g6cVar = (g6c) view;
        boolean z3 = false;
        if (cdcVar.s) {
            g6cVar.f();
        } else {
            Object obj = cdcVar.H;
            if (obj == null) {
                if (cdcVar.d == -2) {
                    g6cVar.c();
                } else {
                    if ((cdcVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    g6cVar.d(z2, cdcVar.r, cdcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z4 = cdcVar.J;
                long j = cdcVar.y;
                if (!z4) {
                    g6cVar.g(j, (TLRPC.TL_forumTopic) obj, cdcVar.e);
                } else {
                    g6cVar.b(j, (TLRPC.TL_forumTopic) obj, cdcVar.e);
                }
            }
        }
        if (xyd.a(cdcVar.z, 8)) {
            i = gl.M(10.0f);
        } else {
            i = 0;
        }
        g6cVar.M = i;
        if (qecVar != null && qecVar.k3 && g6cVar.s) {
            z3 = true;
        }
        g6cVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new g6c(i, vsbVar, context);
    }
}
