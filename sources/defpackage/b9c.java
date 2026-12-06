package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class b9c extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        boolean z2;
        c9c c9cVar = (c9c) view;
        boolean z3 = false;
        if (yfcVar.s) {
            c9cVar.e();
        } else {
            Object obj = yfcVar.H;
            if (obj == null) {
                if (yfcVar.C == -2) {
                    c9cVar.b(yfcVar.r, yfcVar.e);
                } else {
                    if ((yfcVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    c9cVar.c(z2, yfcVar.r, yfcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (!yfcVar.J) {
                    c9cVar.f((TLRPC.TL_forumTopic) obj, yfcVar.e);
                } else {
                    c9cVar.a(yfcVar.y, (TLRPC.TL_forumTopic) obj, yfcVar.e);
                }
            }
        }
        if (mhcVar != null && mhcVar.l3 && c9cVar.F) {
            z3 = true;
        }
        c9cVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new c9c(i, nvbVar, context);
    }
}
