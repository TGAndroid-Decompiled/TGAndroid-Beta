package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class d5c extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        boolean z2;
        int i;
        e5c e5cVar = (e5c) view;
        boolean z3 = false;
        if (accVar.s) {
            e5cVar.f();
        } else {
            Object obj = accVar.H;
            if (obj == null) {
                if (accVar.d == -2) {
                    e5cVar.c();
                } else {
                    if ((accVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    e5cVar.d(z2, accVar.r, accVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z4 = accVar.J;
                long j = accVar.y;
                if (!z4) {
                    e5cVar.g(j, (TLRPC.TL_forumTopic) obj, accVar.e);
                } else {
                    e5cVar.b(j, (TLRPC.TL_forumTopic) obj, accVar.e);
                }
            }
        }
        if (uxd.a(accVar.z, 8)) {
            i = hl.M(10.0f);
        } else {
            i = 0;
        }
        e5cVar.M = i;
        if (odcVar != null && odcVar.k3 && e5cVar.s) {
            z3 = true;
        }
        e5cVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new e5c(i, trbVar, context);
    }
}
