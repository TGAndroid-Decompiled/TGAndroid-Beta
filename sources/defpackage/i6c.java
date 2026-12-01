package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class i6c extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        boolean z2;
        int i;
        j6c j6cVar = (j6c) view;
        boolean z3 = false;
        if (fdcVar.s) {
            j6cVar.f();
        } else {
            Object obj = fdcVar.H;
            if (obj == null) {
                if (fdcVar.d == -2) {
                    j6cVar.c();
                } else {
                    if ((fdcVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    j6cVar.d(z2, fdcVar.r, fdcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z4 = fdcVar.J;
                long j = fdcVar.y;
                if (!z4) {
                    j6cVar.g(j, (TLRPC.TL_forumTopic) obj, fdcVar.e);
                } else {
                    j6cVar.b(j, (TLRPC.TL_forumTopic) obj, fdcVar.e);
                }
            }
        }
        if (azd.a(fdcVar.z, 8)) {
            i = gl.M(10.0f);
        } else {
            i = 0;
        }
        j6cVar.M = i;
        if (tecVar != null && tecVar.k3 && j6cVar.s) {
            z3 = true;
        }
        j6cVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new j6c(i, ysbVar, context);
    }
}
