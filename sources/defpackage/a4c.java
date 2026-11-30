package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class a4c extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        boolean z2;
        b4c b4cVar = (b4c) view;
        boolean z3 = false;
        if (tacVar.s) {
            b4cVar.e();
        } else {
            Object obj = tacVar.H;
            if (obj == null) {
                if (tacVar.C == -2) {
                    b4cVar.b(tacVar.r, tacVar.e);
                } else {
                    if ((tacVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    b4cVar.c(z2, tacVar.r, tacVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (!tacVar.J) {
                    b4cVar.f((TLRPC.TL_forumTopic) obj, tacVar.e);
                } else {
                    b4cVar.a(tacVar.y, (TLRPC.TL_forumTopic) obj, tacVar.e);
                }
            }
        }
        if (hccVar != null && hccVar.k3 && b4cVar.F) {
            z3 = true;
        }
        b4cVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new b4c(i, kqbVar, context);
    }
}
