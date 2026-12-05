package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class r8c extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        boolean z2;
        int i;
        s8c s8cVar = (s8c) view;
        boolean z3 = false;
        if (rfcVar.s) {
            s8cVar.f();
        } else {
            Object obj = rfcVar.H;
            if (obj == null) {
                if (rfcVar.d == -2) {
                    s8cVar.c();
                } else {
                    if ((rfcVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    s8cVar.d(z2, rfcVar.r, rfcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z4 = rfcVar.J;
                long j = rfcVar.y;
                if (!z4) {
                    s8cVar.g(j, (TLRPC.TL_forumTopic) obj, rfcVar.e);
                } else {
                    s8cVar.b(j, (TLRPC.TL_forumTopic) obj, rfcVar.e);
                }
            }
        }
        if (q1e.a(rfcVar.z, 8)) {
            i = pl.M(10.0f);
        } else {
            i = 0;
        }
        s8cVar.M = i;
        if (fhcVar != null && fhcVar.k3 && s8cVar.s) {
            z3 = true;
        }
        s8cVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new s8c(i, hvbVar, context);
    }
}
