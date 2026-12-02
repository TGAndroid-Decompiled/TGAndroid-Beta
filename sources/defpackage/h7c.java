package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class h7c extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        boolean z2;
        i7c i7cVar = (i7c) view;
        boolean z3 = false;
        if (cecVar.s) {
            i7cVar.e();
        } else {
            Object obj = cecVar.H;
            if (obj == null) {
                if (cecVar.C == -2) {
                    i7cVar.b(cecVar.r, cecVar.e);
                } else {
                    if ((cecVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i7cVar.c(z2, cecVar.r, cecVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (!cecVar.J) {
                    i7cVar.f((TLRPC.TL_forumTopic) obj, cecVar.e);
                } else {
                    i7cVar.a(cecVar.y, (TLRPC.TL_forumTopic) obj, cecVar.e);
                }
            }
        }
        if (qfcVar != null && qfcVar.k3 && i7cVar.F) {
            z3 = true;
        }
        i7cVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new i7c(i, stbVar, context);
    }
}
