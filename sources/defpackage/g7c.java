package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class g7c extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        boolean z2;
        h7c h7cVar = (h7c) view;
        boolean z3 = false;
        if (becVar.s) {
            h7cVar.e();
        } else {
            Object obj = becVar.H;
            if (obj == null) {
                if (becVar.C == -2) {
                    h7cVar.b(becVar.r, becVar.e);
                } else {
                    if ((becVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    h7cVar.c(z2, becVar.r, becVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (!becVar.J) {
                    h7cVar.f((TLRPC.TL_forumTopic) obj, becVar.e);
                } else {
                    h7cVar.a(becVar.y, (TLRPC.TL_forumTopic) obj, becVar.e);
                }
            }
        }
        if (pfcVar != null && pfcVar.k3 && h7cVar.F) {
            z3 = true;
        }
        h7cVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new h7c(i, rtbVar, context);
    }
}
