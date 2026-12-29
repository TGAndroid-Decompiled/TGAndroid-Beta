package defpackage;

import android.content.Context;
import android.view.View;
public final class n03 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        sca scaVar = (sca) view;
        scaVar.w = (nbd) v6fVar.H;
        scaVar.f();
        scaVar.setDivider(z);
        scaVar.c(v6fVar.e, false);
    }

    @Override
    public final boolean c(v6f v6fVar, v6f v6fVar2) {
        return v6fVar.K(v6fVar2);
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        sca scaVar = new sca(context, uleVar);
        scaVar.setBackground(null);
        return scaVar;
    }

    @Override
    public final boolean e(v6f v6fVar, v6f v6fVar2) {
        return v6fVar.L(v6fVar2);
    }
}
