package defpackage;

import android.content.Context;
import android.view.View;
public final class i6b extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void a(rb9 rb9Var, View view, aff affVar) {
        boolean z;
        j6b j6bVar = (j6b) view;
        boolean z2 = false;
        if (affVar != null && affVar.e) {
            z = true;
        } else {
            z = false;
        }
        j6bVar.b(z, true);
        if ((rb9Var instanceof pgf) && ((pgf) rb9Var).n3) {
            z2 = true;
        }
        j6bVar.c(z2);
    }

    @Override
    public final void b(android.view.View r4, defpackage.aff r5, boolean r6, defpackage.kgf r7, defpackage.pgf r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i6b.b(android.view.View, aff, boolean, kgf, pgf):void");
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        j6b j6bVar = new j6b(context, 1);
        if (rb9Var instanceof pgf) {
            j6bVar.setOnReorderButtonTouchListener(new h8((pgf) rb9Var, j6bVar, (byte) 7));
        }
        return j6bVar;
    }
}
