package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class gmc extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        boolean z2;
        hmc hmcVar = (hmc) view;
        boolean z3 = false;
        if (htcVar.s) {
            hmcVar.e();
        } else {
            Object obj = htcVar.H;
            if (obj == null) {
                if (htcVar.C == -2) {
                    hmcVar.b(htcVar.r, htcVar.e);
                } else {
                    if ((htcVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    hmcVar.c(z2, htcVar.r, htcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (!htcVar.J) {
                    hmcVar.f((TLRPC.TL_forumTopic) obj, htcVar.e);
                } else {
                    hmcVar.a(htcVar.y, (TLRPC.TL_forumTopic) obj, htcVar.e);
                }
            }
        }
        if (yucVar != null && yucVar.n3 && hmcVar.I) {
            z3 = true;
        }
        hmcVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new hmc(i, h8cVar, context);
    }
}
