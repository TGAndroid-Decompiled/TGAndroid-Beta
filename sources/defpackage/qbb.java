package defpackage;

import android.content.Context;
import android.view.View;
public final class qbb extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void a(kf9 kf9Var, View view, d3f d3fVar) {
        boolean z;
        rbb rbbVar = (rbb) view;
        boolean z2 = false;
        if (d3fVar != null && d3fVar.e) {
            z = true;
        } else {
            z = false;
        }
        rbbVar.b(z, true);
        if ((kf9Var instanceof t4f) && ((t4f) kf9Var).n3) {
            z2 = true;
        }
        rbbVar.c(z2);
    }

    @Override
    public final void b(android.view.View r4, defpackage.d3f r5, boolean r6, defpackage.o4f r7, defpackage.t4f r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qbb.b(android.view.View, d3f, boolean, o4f, t4f):void");
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        rbb rbbVar = new rbb(context, 1);
        if (kf9Var instanceof t4f) {
            rbbVar.setOnReorderButtonTouchListener(new f8((t4f) kf9Var, rbbVar, (byte) 7));
        }
        return rbbVar;
    }
}
