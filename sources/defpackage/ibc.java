package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ibc extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        boolean z2;
        jbc jbcVar = (jbc) view;
        boolean z3 = false;
        if (zhcVar.s) {
            jbcVar.e();
        } else {
            Object obj = zhcVar.H;
            if (obj == null) {
                if (zhcVar.C == -2) {
                    jbcVar.b(zhcVar.r, zhcVar.e);
                } else {
                    if ((zhcVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    jbcVar.c(z2, zhcVar.r, zhcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (!zhcVar.J) {
                    jbcVar.f((TLRPC.TL_forumTopic) obj, zhcVar.e);
                } else {
                    jbcVar.a(zhcVar.y, (TLRPC.TL_forumTopic) obj, zhcVar.e);
                }
            }
        }
        if (pjcVar != null && pjcVar.l3 && jbcVar.F) {
            z3 = true;
        }
        jbcVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new jbc(i, rxbVar, context);
    }
}
