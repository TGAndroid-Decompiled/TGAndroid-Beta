package defpackage;

import android.content.Context;
import android.view.View;
public final class vhb extends u6f {
    public static final int c = 0;
    public us2 b;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void a(ch9 ch9Var, View view, v6f v6fVar) {
        boolean z;
        qsa qsaVar = (qsa) view;
        if (v6fVar != null && v6fVar.h) {
            z = true;
        } else {
            z = false;
        }
        qsaVar.l(z, false);
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        qsa qsaVar = (qsa) view;
        qsaVar.k(v6fVar.w, (dc7) v6fVar.H, false);
        qsaVar.j(v6fVar.e, false);
        qsaVar.l(v6fVar.h, false);
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        if (this.b == null) {
            this.b = new us2(context, uleVar);
        }
        qsa qsaVar = new qsa(context, this.b, i);
        qsaVar.A0 = true;
        qsaVar.h0 = true;
        return qsaVar;
    }

    @Override
    public final boolean e(v6f v6fVar, v6f v6fVar2) {
        if (v6fVar.r == v6fVar2.r && v6fVar.e == v6fVar2.e && v6fVar.C == v6fVar2.C) {
            return true;
        }
        return false;
    }
}
