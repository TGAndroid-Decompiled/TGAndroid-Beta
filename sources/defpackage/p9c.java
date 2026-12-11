package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class p9c extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        boolean z2;
        q9c q9cVar = (q9c) view;
        boolean z3 = false;
        if (ggcVar.s) {
            q9cVar.e();
        } else {
            Object obj = ggcVar.H;
            if (obj == null) {
                if (ggcVar.C == -2) {
                    q9cVar.b(ggcVar.r, ggcVar.e);
                } else {
                    if ((ggcVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    q9cVar.c(z2, ggcVar.r, ggcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (!ggcVar.J) {
                    q9cVar.f((TLRPC.TL_forumTopic) obj, ggcVar.e);
                } else {
                    q9cVar.a(ggcVar.y, (TLRPC.TL_forumTopic) obj, ggcVar.e);
                }
            }
        }
        if (whcVar != null && whcVar.l3 && q9cVar.F) {
            z3 = true;
        }
        q9cVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new q9c(i, ewbVar, context);
    }
}
