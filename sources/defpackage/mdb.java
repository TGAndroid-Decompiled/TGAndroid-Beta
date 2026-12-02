package defpackage;

import android.content.Context;
import android.view.View;
public final class mdb extends bec {
    public static final int c = 0;
    public ns2 b;

    static {
        bec.h(new bec());
    }

    @Override
    public final void a(mc9 mc9Var, View view, cec cecVar) {
        boolean z;
        yoa yoaVar = (yoa) view;
        if (cecVar != null && cecVar.h) {
            z = true;
        } else {
            z = false;
        }
        yoaVar.l(z, false);
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        yoa yoaVar = (yoa) view;
        yoaVar.k(cecVar.w, (t87) cecVar.H, false);
        yoaVar.i(cecVar.e, false);
        yoaVar.l(cecVar.h, false);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        if (this.b == null) {
            this.b = new ns2(context, stbVar);
        }
        yoa yoaVar = new yoa(context, this.b, i);
        yoaVar.x0 = true;
        yoaVar.e0 = true;
        return yoaVar;
    }

    @Override
    public final boolean e(cec cecVar, cec cecVar2) {
        if (cecVar.r == cecVar2.r && cecVar.e == cecVar2.e && cecVar.C == cecVar2.C) {
            return true;
        }
        return false;
    }
}
