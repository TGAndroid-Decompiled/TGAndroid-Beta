package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class k6c extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        boolean z2;
        int i;
        l6c l6cVar = (l6c) view;
        boolean z3 = false;
        if (hdcVar.s) {
            l6cVar.f();
        } else {
            Object obj = hdcVar.H;
            if (obj == null) {
                if (hdcVar.d == -2) {
                    l6cVar.c();
                } else {
                    if ((hdcVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    l6cVar.d(z2, hdcVar.r, hdcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z4 = hdcVar.J;
                long j = hdcVar.y;
                if (!z4) {
                    l6cVar.g(j, (TLRPC.TL_forumTopic) obj, hdcVar.e);
                } else {
                    l6cVar.b(j, (TLRPC.TL_forumTopic) obj, hdcVar.e);
                }
            }
        }
        if (bzd.a(hdcVar.z, 8)) {
            i = gl.M(10.0f);
        } else {
            i = 0;
        }
        l6cVar.M = i;
        if (vecVar != null && vecVar.k3 && l6cVar.s) {
            z3 = true;
        }
        l6cVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new l6c(i, atbVar, context);
    }
}
