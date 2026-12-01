package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class m6c extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        boolean z2;
        n6c n6cVar = (n6c) view;
        boolean z3 = false;
        if (fdcVar.s) {
            n6cVar.e();
        } else {
            Object obj = fdcVar.H;
            if (obj == null) {
                if (fdcVar.C == -2) {
                    n6cVar.b(fdcVar.r, fdcVar.e);
                } else {
                    if ((fdcVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    n6cVar.c(z2, fdcVar.r, fdcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (!fdcVar.J) {
                    n6cVar.f((TLRPC.TL_forumTopic) obj, fdcVar.e);
                } else {
                    n6cVar.a(fdcVar.y, (TLRPC.TL_forumTopic) obj, fdcVar.e);
                }
            }
        }
        if (tecVar != null && tecVar.k3 && n6cVar.F) {
            z3 = true;
        }
        n6cVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new n6c(i, ysbVar, context);
    }
}
