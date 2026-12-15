package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class pbc extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        boolean z2;
        int i;
        qbc qbcVar = (qbc) view;
        boolean z3 = false;
        if (kicVar.s) {
            qbcVar.f();
        } else {
            Object obj = kicVar.H;
            if (obj == null) {
                if (kicVar.d == -2) {
                    qbcVar.c();
                } else {
                    if ((kicVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    qbcVar.d(z2, kicVar.r, kicVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z4 = kicVar.J;
                long j = kicVar.y;
                if (!z4) {
                    qbcVar.g(j, (TLRPC.TL_forumTopic) obj, kicVar.e);
                } else {
                    qbcVar.b(j, (TLRPC.TL_forumTopic) obj, kicVar.e);
                }
            }
        }
        if (n4e.a(kicVar.z, 8)) {
            i = bm.M(10.0f);
        } else {
            i = 0;
        }
        qbcVar.M = i;
        if (akcVar != null && akcVar.l3 && qbcVar.s) {
            z3 = true;
        }
        qbcVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new qbc(i, cybVar, context);
    }
}
