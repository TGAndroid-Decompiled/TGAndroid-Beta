package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class lze extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        boolean z2;
        int i;
        mze mzeVar = (mze) view;
        boolean z3 = false;
        if (v6fVar.s) {
            mzeVar.f();
        } else {
            Object obj = v6fVar.H;
            if (obj == null) {
                if (v6fVar.d == -2) {
                    mzeVar.c();
                } else {
                    if ((v6fVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    mzeVar.d(z2, v6fVar.r, v6fVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z4 = v6fVar.J;
                long j = v6fVar.y;
                if (!z4) {
                    mzeVar.g(j, (TLRPC.TL_forumTopic) obj, v6fVar.e);
                } else {
                    mzeVar.b(j, (TLRPC.TL_forumTopic) obj, v6fVar.e);
                }
            }
        }
        if (uvg.a(v6fVar.z, 8)) {
            i = nm.M(10.0f);
        } else {
            i = 0;
        }
        mzeVar.P = i;
        if (l8fVar != null && l8fVar.n3 && mzeVar.s) {
            z3 = true;
        }
        mzeVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new mze(i, uleVar, context);
    }
}
