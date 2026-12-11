package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class l9c extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        boolean z2;
        int i;
        m9c m9cVar = (m9c) view;
        boolean z3 = false;
        if (ggcVar.s) {
            m9cVar.f();
        } else {
            Object obj = ggcVar.H;
            if (obj == null) {
                if (ggcVar.d == -2) {
                    m9cVar.c();
                } else {
                    if ((ggcVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    m9cVar.d(z2, ggcVar.r, ggcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z4 = ggcVar.J;
                long j = ggcVar.y;
                if (!z4) {
                    m9cVar.g(j, (TLRPC.TL_forumTopic) obj, ggcVar.e);
                } else {
                    m9cVar.b(j, (TLRPC.TL_forumTopic) obj, ggcVar.e);
                }
            }
        }
        if (h2e.a(ggcVar.z, 8)) {
            i = am.M(10.0f);
        } else {
            i = 0;
        }
        m9cVar.M = i;
        if (whcVar != null && whcVar.l3 && m9cVar.s) {
            z3 = true;
        }
        m9cVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new m9c(i, ewbVar, context);
    }
}
