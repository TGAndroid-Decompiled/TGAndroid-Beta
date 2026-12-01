package defpackage;

import android.content.Context;
import android.view.View;
public final class scb extends edc {
    public static final int c = 0;
    public as2 b;

    static {
        edc.h(new edc());
    }

    @Override
    public final void a(tb9 tb9Var, View view, fdc fdcVar) {
        boolean z;
        ioa ioaVar = (ioa) view;
        if (fdcVar != null && fdcVar.h) {
            z = true;
        } else {
            z = false;
        }
        ioaVar.l(z, false);
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        ioa ioaVar = (ioa) view;
        ioaVar.k(fdcVar.w, (a87) fdcVar.H, false);
        ioaVar.i(fdcVar.e, false);
        ioaVar.l(fdcVar.h, false);
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        if (this.b == null) {
            this.b = new as2(context, ysbVar);
        }
        ioa ioaVar = new ioa(context, this.b, i);
        ioaVar.x0 = true;
        ioaVar.e0 = true;
        return ioaVar;
    }

    @Override
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        if (fdcVar.r == fdcVar2.r && fdcVar.e == fdcVar2.e && fdcVar.C == fdcVar2.C) {
            return true;
        }
        return false;
    }
}
