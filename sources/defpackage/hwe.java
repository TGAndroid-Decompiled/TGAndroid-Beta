package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class hwe extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        boolean z2;
        int i;
        iwe iweVar = (iwe) view;
        boolean z3 = false;
        if (d3fVar.s) {
            iweVar.f();
        } else {
            Object obj = d3fVar.H;
            if (obj == null) {
                if (d3fVar.d == -2) {
                    iweVar.c();
                } else {
                    if ((d3fVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    iweVar.d(z2, d3fVar.r, d3fVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z4 = d3fVar.J;
                long j = d3fVar.y;
                if (!z4) {
                    iweVar.g(j, (TLRPC.TL_forumTopic) obj, d3fVar.e);
                } else {
                    iweVar.b(j, (TLRPC.TL_forumTopic) obj, d3fVar.e);
                }
            }
        }
        if (esg.a(d3fVar.z, 8)) {
            i = nm.M(10.0f);
        } else {
            i = 0;
        }
        iweVar.P = i;
        if (t4fVar != null && t4fVar.n3 && iweVar.s) {
            z3 = true;
        }
        iweVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new iwe(i, wieVar, context);
    }
}
