package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class o6c extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        boolean z2;
        p6c p6cVar = (p6c) view;
        boolean z3 = false;
        if (hdcVar.s) {
            p6cVar.e();
        } else {
            Object obj = hdcVar.H;
            if (obj == null) {
                if (hdcVar.C == -2) {
                    p6cVar.b(hdcVar.r, hdcVar.e);
                } else {
                    if ((hdcVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    p6cVar.c(z2, hdcVar.r, hdcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (!hdcVar.J) {
                    p6cVar.f((TLRPC.TL_forumTopic) obj, hdcVar.e);
                } else {
                    p6cVar.a(hdcVar.y, (TLRPC.TL_forumTopic) obj, hdcVar.e);
                }
            }
        }
        if (vecVar != null && vecVar.k3 && p6cVar.F) {
            z3 = true;
        }
        p6cVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new p6c(i, atbVar, context);
    }
}
