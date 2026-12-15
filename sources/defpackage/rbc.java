package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class rbc extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        boolean z2;
        sbc sbcVar = (sbc) view;
        boolean z3 = false;
        if (iicVar.s) {
            sbcVar.e();
        } else {
            Object obj = iicVar.H;
            if (obj == null) {
                if (iicVar.C == -2) {
                    sbcVar.b(iicVar.r, iicVar.e);
                } else {
                    if ((iicVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    sbcVar.c(z2, iicVar.r, iicVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (!iicVar.J) {
                    sbcVar.f((TLRPC.TL_forumTopic) obj, iicVar.e);
                } else {
                    sbcVar.a(iicVar.y, (TLRPC.TL_forumTopic) obj, iicVar.e);
                }
            }
        }
        if (yjcVar != null && yjcVar.l3 && sbcVar.F) {
            z3 = true;
        }
        sbcVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new sbc(i, aybVar, context);
    }
}
