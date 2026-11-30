package defpackage;

import android.content.Context;
import android.view.View;
public final class e6b extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void a(l99 l99Var, View view, tac tacVar) {
        boolean z;
        f6b f6bVar = (f6b) view;
        boolean z2 = false;
        if (tacVar != null && tacVar.e) {
            z = true;
        } else {
            z = false;
        }
        f6bVar.b(z, true);
        if ((l99Var instanceof hcc) && ((hcc) l99Var).k3) {
            z2 = true;
        }
        f6bVar.c(z2);
    }

    @Override
    public final void b(android.view.View r4, defpackage.tac r5, boolean r6, defpackage.ccc r7, defpackage.hcc r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e6b.b(android.view.View, tac, boolean, ccc, hcc):void");
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        f6b f6bVar = new f6b(context, 1);
        if (l99Var instanceof hcc) {
            f6bVar.setOnReorderButtonTouchListener(new f8((hcc) l99Var, f6bVar, (byte) 7));
        }
        return f6bVar;
    }
}
