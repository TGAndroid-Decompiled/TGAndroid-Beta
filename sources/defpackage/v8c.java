package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class v8c extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        boolean z2;
        w8c w8cVar = (w8c) view;
        boolean z3 = false;
        if (rfcVar.s) {
            w8cVar.e();
        } else {
            Object obj = rfcVar.H;
            if (obj == null) {
                if (rfcVar.C == -2) {
                    w8cVar.b(rfcVar.r, rfcVar.e);
                } else {
                    if ((rfcVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    w8cVar.c(z2, rfcVar.r, rfcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (!rfcVar.J) {
                    w8cVar.f((TLRPC.TL_forumTopic) obj, rfcVar.e);
                } else {
                    w8cVar.a(rfcVar.y, (TLRPC.TL_forumTopic) obj, rfcVar.e);
                }
            }
        }
        if (fhcVar != null && fhcVar.k3 && w8cVar.F) {
            z3 = true;
        }
        w8cVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new w8c(i, hvbVar, context);
    }
}
