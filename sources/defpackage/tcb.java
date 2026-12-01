package defpackage;

import android.content.Context;
import android.view.View;
public final class tcb extends gdc {
    public static final int c = 0;
    public as2 b;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void a(ub9 ub9Var, View view, hdc hdcVar) {
        boolean z;
        joa joaVar = (joa) view;
        if (hdcVar != null && hdcVar.h) {
            z = true;
        } else {
            z = false;
        }
        joaVar.l(z, false);
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        joa joaVar = (joa) view;
        joaVar.k(hdcVar.w, (z77) hdcVar.H, false);
        joaVar.i(hdcVar.e, false);
        joaVar.l(hdcVar.h, false);
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        if (this.b == null) {
            this.b = new as2(context, atbVar);
        }
        joa joaVar = new joa(context, this.b, i);
        joaVar.x0 = true;
        joaVar.e0 = true;
        return joaVar;
    }

    @Override
    public final boolean e(hdc hdcVar, hdc hdcVar2) {
        if (hdcVar.r == hdcVar2.r && hdcVar.e == hdcVar2.e && hdcVar.C == hdcVar2.C) {
            return true;
        }
        return false;
    }
}
