package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class iec extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        boolean z2;
        jec jecVar = (jec) view;
        boolean z3 = false;
        if (ykcVar.s) {
            jecVar.e();
        } else {
            Object obj = ykcVar.H;
            if (obj == null) {
                if (ykcVar.C == -2) {
                    jecVar.b(ykcVar.r, ykcVar.e);
                } else {
                    if ((ykcVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    jecVar.c(z2, ykcVar.r, ykcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (!ykcVar.J) {
                    jecVar.f((TLRPC.TL_forumTopic) obj, ykcVar.e);
                } else {
                    jecVar.a(ykcVar.y, (TLRPC.TL_forumTopic) obj, ykcVar.e);
                }
            }
        }
        if (pmcVar != null && pmcVar.k3 && jecVar.F) {
            z3 = true;
        }
        jecVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new jec(i, k0cVar, context);
    }
}
