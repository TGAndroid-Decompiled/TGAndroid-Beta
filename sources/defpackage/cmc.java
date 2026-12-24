package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class cmc extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        boolean z2;
        int i;
        dmc dmcVar = (dmc) view;
        boolean z3 = false;
        if (htcVar.s) {
            dmcVar.f();
        } else {
            Object obj = htcVar.H;
            if (obj == null) {
                if (htcVar.d == -2) {
                    dmcVar.c();
                } else {
                    if ((htcVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    dmcVar.d(z2, htcVar.r, htcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z4 = htcVar.J;
                long j = htcVar.y;
                if (!z4) {
                    dmcVar.g(j, (TLRPC.TL_forumTopic) obj, htcVar.e);
                } else {
                    dmcVar.b(j, (TLRPC.TL_forumTopic) obj, htcVar.e);
                }
            }
        }
        if (the.a(htcVar.z, 8)) {
            i = cn.M(10.0f);
        } else {
            i = 0;
        }
        dmcVar.P = i;
        if (yucVar != null && yucVar.n3 && dmcVar.s) {
            z3 = true;
        }
        dmcVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new dmc(i, h8cVar, context);
    }
}
