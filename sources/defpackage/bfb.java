package defpackage;

import android.content.Context;
import android.view.View;
public final class bfb extends qfc {
    public static final int c = 0;
    public os2 b;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void a(td9 td9Var, View view, rfc rfcVar) {
        boolean z;
        fqa fqaVar = (fqa) view;
        if (rfcVar != null && rfcVar.h) {
            z = true;
        } else {
            z = false;
        }
        fqaVar.l(z, false);
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        fqa fqaVar = (fqa) view;
        fqaVar.k(rfcVar.w, (e97) rfcVar.H, false);
        fqaVar.i(rfcVar.e, false);
        fqaVar.l(rfcVar.h, false);
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        if (this.b == null) {
            this.b = new os2(context, hvbVar);
        }
        fqa fqaVar = new fqa(context, this.b, i);
        fqaVar.x0 = true;
        fqaVar.e0 = true;
        return fqaVar;
    }

    @Override
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        if (rfcVar.r == rfcVar2.r && rfcVar.e == rfcVar2.e && rfcVar.C == rfcVar2.C) {
            return true;
        }
        return false;
    }
}
