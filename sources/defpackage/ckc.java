package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ckc extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        boolean z2;
        dkc dkcVar = (dkc) view;
        boolean z3 = false;
        if (zqcVar.s) {
            dkcVar.e();
        } else {
            Object obj = zqcVar.H;
            if (obj == null) {
                if (zqcVar.C == -2) {
                    dkcVar.b(zqcVar.r, zqcVar.e);
                } else {
                    if ((zqcVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    dkcVar.c(z2, zqcVar.r, zqcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (!zqcVar.J) {
                    dkcVar.f((TLRPC.TL_forumTopic) obj, zqcVar.e);
                } else {
                    dkcVar.a(zqcVar.y, (TLRPC.TL_forumTopic) obj, zqcVar.e);
                }
            }
        }
        if (qscVar != null && qscVar.o3 && dkcVar.I) {
            z3 = true;
        }
        dkcVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new dkc(i, f6cVar, context);
    }
}
