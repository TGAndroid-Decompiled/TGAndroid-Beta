package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class skc extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        boolean z2;
        int i;
        tkc tkcVar = (tkc) view;
        boolean z3 = false;
        if (yrcVar.s) {
            tkcVar.f();
        } else {
            Object obj = yrcVar.H;
            if (obj == null) {
                if (yrcVar.d == -2) {
                    tkcVar.c();
                } else {
                    if ((yrcVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    tkcVar.d(z2, yrcVar.r, yrcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z4 = yrcVar.J;
                long j = yrcVar.y;
                if (!z4) {
                    tkcVar.g(j, (TLRPC.TL_forumTopic) obj, yrcVar.e);
                } else {
                    tkcVar.b(j, (TLRPC.TL_forumTopic) obj, yrcVar.e);
                }
            }
        }
        if (pge.a(yrcVar.z, 8)) {
            i = cn.M(10.0f);
        } else {
            i = 0;
        }
        tkcVar.P = i;
        if (ptcVar != null && ptcVar.n3 && tkcVar.s) {
            z3 = true;
        }
        tkcVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new tkc(i, z6cVar, context);
    }
}
