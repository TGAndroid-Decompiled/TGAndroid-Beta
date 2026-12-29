package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class pze extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        boolean z2;
        qze qzeVar = (qze) view;
        boolean z3 = false;
        if (v6fVar.s) {
            qzeVar.e();
        } else {
            Object obj = v6fVar.H;
            if (obj == null) {
                if (v6fVar.C == -2) {
                    qzeVar.b(v6fVar.r, v6fVar.e);
                } else {
                    if ((v6fVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    qzeVar.c(z2, v6fVar.r, v6fVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (!v6fVar.J) {
                    qzeVar.f((TLRPC.TL_forumTopic) obj, v6fVar.e);
                } else {
                    qzeVar.a(v6fVar.y, (TLRPC.TL_forumTopic) obj, v6fVar.e);
                }
            }
        }
        if (l8fVar != null && l8fVar.n3 && qzeVar.I) {
            z3 = true;
        }
        qzeVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new qze(i, uleVar, context);
    }
}
