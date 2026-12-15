package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ebc extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        boolean z2;
        int i;
        fbc fbcVar = (fbc) view;
        boolean z3 = false;
        if (zhcVar.s) {
            fbcVar.f();
        } else {
            Object obj = zhcVar.H;
            if (obj == null) {
                if (zhcVar.d == -2) {
                    fbcVar.c();
                } else {
                    if ((zhcVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    fbcVar.d(z2, zhcVar.r, zhcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z4 = zhcVar.J;
                long j = zhcVar.y;
                if (!z4) {
                    fbcVar.g(j, (TLRPC.TL_forumTopic) obj, zhcVar.e);
                } else {
                    fbcVar.b(j, (TLRPC.TL_forumTopic) obj, zhcVar.e);
                }
            }
        }
        if (z3e.a(zhcVar.z, 8)) {
            i = bm.M(10.0f);
        } else {
            i = 0;
        }
        fbcVar.M = i;
        if (pjcVar != null && pjcVar.l3 && fbcVar.s) {
            z3 = true;
        }
        fbcVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new fbc(i, rxbVar, context);
    }
}
