package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class tbc extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        boolean z2;
        ubc ubcVar = (ubc) view;
        boolean z3 = false;
        if (kicVar.s) {
            ubcVar.e();
        } else {
            Object obj = kicVar.H;
            if (obj == null) {
                if (kicVar.C == -2) {
                    ubcVar.b(kicVar.r, kicVar.e);
                } else {
                    if ((kicVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ubcVar.c(z2, kicVar.r, kicVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (!kicVar.J) {
                    ubcVar.f((TLRPC.TL_forumTopic) obj, kicVar.e);
                } else {
                    ubcVar.a(kicVar.y, (TLRPC.TL_forumTopic) obj, kicVar.e);
                }
            }
        }
        if (akcVar != null && akcVar.l3 && ubcVar.F) {
            z3 = true;
        }
        ubcVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new ubc(i, cybVar, context);
    }
}
