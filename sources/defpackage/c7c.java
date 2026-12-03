package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class c7c extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        boolean z2;
        int i;
        d7c d7cVar = (d7c) view;
        boolean z3 = false;
        if (becVar.s) {
            d7cVar.f();
        } else {
            Object obj = becVar.H;
            if (obj == null) {
                if (becVar.d == -2) {
                    d7cVar.c();
                } else {
                    if ((becVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    d7cVar.d(z2, becVar.r, becVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z4 = becVar.J;
                long j = becVar.y;
                if (!z4) {
                    d7cVar.g(j, (TLRPC.TL_forumTopic) obj, becVar.e);
                } else {
                    d7cVar.b(j, (TLRPC.TL_forumTopic) obj, becVar.e);
                }
            }
        }
        if (a0e.a(becVar.z, 8)) {
            i = ol.M(10.0f);
        } else {
            i = 0;
        }
        d7cVar.M = i;
        if (pfcVar != null && pfcVar.k3 && d7cVar.s) {
            z3 = true;
        }
        d7cVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new d7c(i, rtbVar, context);
    }
}
