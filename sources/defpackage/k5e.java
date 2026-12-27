package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class k5e extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        boolean z2;
        l5e l5eVar = (l5e) view;
        boolean z3 = false;
        if (lceVar.s) {
            l5eVar.e();
        } else {
            Object obj = lceVar.H;
            if (obj == null) {
                if (lceVar.C == -2) {
                    l5eVar.b(lceVar.r, lceVar.e);
                } else {
                    if ((lceVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    l5eVar.c(z2, lceVar.r, lceVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (!lceVar.J) {
                    l5eVar.f((TLRPC.TL_forumTopic) obj, lceVar.e);
                } else {
                    l5eVar.a(lceVar.y, (TLRPC.TL_forumTopic) obj, lceVar.e);
                }
            }
        }
        if (ceeVar != null && ceeVar.n3 && l5eVar.I) {
            z3 = true;
        }
        l5eVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new l5e(i, krdVar, context);
    }
}
