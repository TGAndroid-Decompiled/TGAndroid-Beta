package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class lbc extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        boolean z2;
        int i;
        mbc mbcVar = (mbc) view;
        boolean z3 = false;
        if (gicVar.s) {
            mbcVar.f();
        } else {
            Object obj = gicVar.H;
            if (obj == null) {
                if (gicVar.d == -2) {
                    mbcVar.c();
                } else {
                    if ((gicVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    mbcVar.d(z2, gicVar.r, gicVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z4 = gicVar.J;
                long j = gicVar.y;
                if (!z4) {
                    mbcVar.g(j, (TLRPC.TL_forumTopic) obj, gicVar.e);
                } else {
                    mbcVar.b(j, (TLRPC.TL_forumTopic) obj, gicVar.e);
                }
            }
        }
        if (j4e.a(gicVar.z, 8)) {
            i = bm.M(10.0f);
        } else {
            i = 0;
        }
        mbcVar.M = i;
        if (wjcVar != null && wjcVar.l3 && mbcVar.s) {
            z3 = true;
        }
        mbcVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new mbc(i, yxbVar, context);
    }
}
