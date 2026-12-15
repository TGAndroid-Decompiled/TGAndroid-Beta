package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class pbc extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        boolean z2;
        qbc qbcVar = (qbc) view;
        boolean z3 = false;
        if (gicVar.s) {
            qbcVar.e();
        } else {
            Object obj = gicVar.H;
            if (obj == null) {
                if (gicVar.C == -2) {
                    qbcVar.b(gicVar.r, gicVar.e);
                } else {
                    if ((gicVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    qbcVar.c(z2, gicVar.r, gicVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (!gicVar.J) {
                    qbcVar.f((TLRPC.TL_forumTopic) obj, gicVar.e);
                } else {
                    qbcVar.a(gicVar.y, (TLRPC.TL_forumTopic) obj, gicVar.e);
                }
            }
        }
        if (wjcVar != null && wjcVar.l3 && qbcVar.F) {
            z3 = true;
        }
        qbcVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new qbc(i, yxbVar, context);
    }
}
