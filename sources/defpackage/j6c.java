package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class j6c extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        boolean z2;
        k6c k6cVar = (k6c) view;
        boolean z3 = false;
        if (cdcVar.s) {
            k6cVar.e();
        } else {
            Object obj = cdcVar.H;
            if (obj == null) {
                if (cdcVar.C == -2) {
                    k6cVar.b(cdcVar.r, cdcVar.e);
                } else {
                    if ((cdcVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    k6cVar.c(z2, cdcVar.r, cdcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (!cdcVar.J) {
                    k6cVar.f((TLRPC.TL_forumTopic) obj, cdcVar.e);
                } else {
                    k6cVar.a(cdcVar.y, (TLRPC.TL_forumTopic) obj, cdcVar.e);
                }
            }
        }
        if (qecVar != null && qecVar.k3 && k6cVar.F) {
            z3 = true;
        }
        k6cVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new k6c(i, vsbVar, context);
    }
}
