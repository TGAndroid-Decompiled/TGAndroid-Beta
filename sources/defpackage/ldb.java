package defpackage;

import android.content.Context;
import android.view.View;
public final class ldb extends aec {
    public static final int c = 0;
    public ns2 b;

    static {
        aec.h(new aec());
    }

    @Override
    public final void a(lc9 lc9Var, View view, bec becVar) {
        boolean z;
        xoa xoaVar = (xoa) view;
        if (becVar != null && becVar.h) {
            z = true;
        } else {
            z = false;
        }
        xoaVar.l(z, false);
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        xoa xoaVar = (xoa) view;
        xoaVar.k(becVar.w, (s87) becVar.H, false);
        xoaVar.i(becVar.e, false);
        xoaVar.l(becVar.h, false);
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        if (this.b == null) {
            this.b = new ns2(context, rtbVar);
        }
        xoa xoaVar = new xoa(context, this.b, i);
        xoaVar.x0 = true;
        xoaVar.e0 = true;
        return xoaVar;
    }

    @Override
    public final boolean e(bec becVar, bec becVar2) {
        if (becVar.r == becVar2.r && becVar.e == becVar2.e && becVar.C == becVar2.C) {
            return true;
        }
        return false;
    }
}
