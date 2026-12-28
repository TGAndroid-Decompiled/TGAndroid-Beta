package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class lwe extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        boolean z2;
        mwe mweVar = (mwe) view;
        boolean z3 = false;
        if (d3fVar.s) {
            mweVar.e();
        } else {
            Object obj = d3fVar.H;
            if (obj == null) {
                if (d3fVar.C == -2) {
                    mweVar.b(d3fVar.r, d3fVar.e);
                } else {
                    if ((d3fVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    mweVar.c(z2, d3fVar.r, d3fVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (!d3fVar.J) {
                    mweVar.f((TLRPC.TL_forumTopic) obj, d3fVar.e);
                } else {
                    mweVar.a(d3fVar.y, (TLRPC.TL_forumTopic) obj, d3fVar.e);
                }
            }
        }
        if (t4fVar != null && t4fVar.n3 && mweVar.I) {
            z3 = true;
        }
        mweVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new mwe(i, wieVar, context);
    }
}
