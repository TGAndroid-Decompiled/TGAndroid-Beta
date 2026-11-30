package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class h5c extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        boolean z2;
        i5c i5cVar = (i5c) view;
        boolean z3 = false;
        if (accVar.s) {
            i5cVar.e();
        } else {
            Object obj = accVar.H;
            if (obj == null) {
                if (accVar.C == -2) {
                    i5cVar.b(accVar.r, accVar.e);
                } else {
                    if ((accVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i5cVar.c(z2, accVar.r, accVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (!accVar.J) {
                    i5cVar.f((TLRPC.TL_forumTopic) obj, accVar.e);
                } else {
                    i5cVar.a(accVar.y, (TLRPC.TL_forumTopic) obj, accVar.e);
                }
            }
        }
        if (odcVar != null && odcVar.k3 && i5cVar.F) {
            z3 = true;
        }
        i5cVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new i5c(i, trbVar, context);
    }
}
