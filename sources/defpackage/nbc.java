package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class nbc extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        boolean z2;
        int i;
        obc obcVar = (obc) view;
        boolean z3 = false;
        if (iicVar.s) {
            obcVar.f();
        } else {
            Object obj = iicVar.H;
            if (obj == null) {
                if (iicVar.d == -2) {
                    obcVar.c();
                } else {
                    if ((iicVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    obcVar.d(z2, iicVar.r, iicVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z4 = iicVar.J;
                long j = iicVar.y;
                if (!z4) {
                    obcVar.g(j, (TLRPC.TL_forumTopic) obj, iicVar.e);
                } else {
                    obcVar.b(j, (TLRPC.TL_forumTopic) obj, iicVar.e);
                }
            }
        }
        if (l4e.a(iicVar.z, 8)) {
            i = bm.M(10.0f);
        } else {
            i = 0;
        }
        obcVar.M = i;
        if (yjcVar != null && yjcVar.l3 && obcVar.s) {
            z3 = true;
        }
        obcVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new obc(i, aybVar, context);
    }
}
