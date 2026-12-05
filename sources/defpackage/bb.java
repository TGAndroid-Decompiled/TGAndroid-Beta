package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class bb extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(android.view.View r27, defpackage.rfc r28, boolean r29, defpackage.ahc r30, defpackage.fhc r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bb.b(android.view.View, rfc, boolean, ahc, fhc):void");
    }

    @Override
    public final boolean c(rfc rfcVar, rfc rfcVar2) {
        if (rfcVar.I == rfcVar2.I && TextUtils.equals(rfcVar.n, rfcVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new cb(context, hvbVar);
    }

    @Override
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        if (rfcVar.I == rfcVar2.I && TextUtils.isEmpty(rfcVar.n) == TextUtils.isEmpty(rfcVar2.n)) {
            return true;
        }
        return false;
    }
}
