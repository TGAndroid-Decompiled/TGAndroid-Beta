package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class g5e extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        boolean z2;
        int i;
        h5e h5eVar = (h5e) view;
        boolean z3 = false;
        if (lceVar.s) {
            h5eVar.f();
        } else {
            Object obj = lceVar.H;
            if (obj == null) {
                if (lceVar.d == -2) {
                    h5eVar.c();
                } else {
                    if ((lceVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    h5eVar.d(z2, lceVar.r, lceVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z4 = lceVar.J;
                long j = lceVar.y;
                if (!z4) {
                    h5eVar.g(j, (TLRPC.TL_forumTopic) obj, lceVar.e);
                } else {
                    h5eVar.b(j, (TLRPC.TL_forumTopic) obj, lceVar.e);
                }
            }
        }
        if (e1g.a(lceVar.z, 8)) {
            i = an.M(10.0f);
        } else {
            i = 0;
        }
        h5eVar.P = i;
        if (ceeVar != null && ceeVar.n3 && h5eVar.s) {
            z3 = true;
        }
        h5eVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new h5e(i, krdVar, context);
    }
}
