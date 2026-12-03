package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class d7c extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        boolean z2;
        int i;
        e7c e7cVar = (e7c) view;
        boolean z3 = false;
        if (cecVar.s) {
            e7cVar.f();
        } else {
            Object obj = cecVar.H;
            if (obj == null) {
                if (cecVar.d == -2) {
                    e7cVar.c();
                } else {
                    if ((cecVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    e7cVar.d(z2, cecVar.r, cecVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z4 = cecVar.J;
                long j = cecVar.y;
                if (!z4) {
                    e7cVar.g(j, (TLRPC.TL_forumTopic) obj, cecVar.e);
                } else {
                    e7cVar.b(j, (TLRPC.TL_forumTopic) obj, cecVar.e);
                }
            }
        }
        if (a0e.a(cecVar.z, 8)) {
            i = pl.M(10.0f);
        } else {
            i = 0;
        }
        e7cVar.M = i;
        if (qfcVar != null && qfcVar.k3 && e7cVar.s) {
            z3 = true;
        }
        e7cVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new e7c(i, stbVar, context);
    }
}
