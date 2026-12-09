package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class v9c extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        boolean z2;
        w9c w9cVar = (w9c) view;
        boolean z3 = false;
        if (sgcVar.s) {
            w9cVar.e();
        } else {
            Object obj = sgcVar.H;
            if (obj == null) {
                if (sgcVar.C == -2) {
                    w9cVar.b(sgcVar.r, sgcVar.e);
                } else {
                    if ((sgcVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    w9cVar.c(z2, sgcVar.r, sgcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (!sgcVar.J) {
                    w9cVar.f((TLRPC.TL_forumTopic) obj, sgcVar.e);
                } else {
                    w9cVar.a(sgcVar.y, (TLRPC.TL_forumTopic) obj, sgcVar.e);
                }
            }
        }
        if (gicVar != null && gicVar.l3 && w9cVar.F) {
            z3 = true;
        }
        w9cVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new w9c(i, iwbVar, context);
    }
}
