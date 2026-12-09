package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class r9c extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        boolean z2;
        int i;
        s9c s9cVar = (s9c) view;
        boolean z3 = false;
        if (sgcVar.s) {
            s9cVar.f();
        } else {
            Object obj = sgcVar.H;
            if (obj == null) {
                if (sgcVar.d == -2) {
                    s9cVar.c();
                } else {
                    if ((sgcVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    s9cVar.d(z2, sgcVar.r, sgcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z4 = sgcVar.J;
                long j = sgcVar.y;
                if (!z4) {
                    s9cVar.g(j, (TLRPC.TL_forumTopic) obj, sgcVar.e);
                } else {
                    s9cVar.b(j, (TLRPC.TL_forumTopic) obj, sgcVar.e);
                }
            }
        }
        if (o2e.a(sgcVar.z, 8)) {
            i = bm.M(10.0f);
        } else {
            i = 0;
        }
        s9cVar.M = i;
        if (gicVar != null && gicVar.l3 && s9cVar.s) {
            z3 = true;
        }
        s9cVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new s9c(i, iwbVar, context);
    }
}
