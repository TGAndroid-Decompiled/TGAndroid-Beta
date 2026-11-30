package defpackage;

import android.content.Context;
import android.view.View;
public final class obb extends zbc {
    public static final int c = 0;
    public hr2 b;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void a(ra9 ra9Var, View view, acc accVar) {
        boolean z;
        cna cnaVar = (cna) view;
        if (accVar != null && accVar.h) {
            z = true;
        } else {
            z = false;
        }
        cnaVar.l(z, false);
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        cna cnaVar = (cna) view;
        cnaVar.k(accVar.w, (a77) accVar.H, false);
        cnaVar.i(accVar.e, false);
        cnaVar.l(accVar.h, false);
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        if (this.b == null) {
            this.b = new hr2(context, trbVar);
        }
        cna cnaVar = new cna(context, this.b, i);
        cnaVar.x0 = true;
        cnaVar.e0 = true;
        return cnaVar;
    }

    @Override
    public final boolean e(acc accVar, acc accVar2) {
        if (accVar.r == accVar2.r && accVar.e == accVar2.e && accVar.C == accVar2.C) {
            return true;
        }
        return false;
    }
}
