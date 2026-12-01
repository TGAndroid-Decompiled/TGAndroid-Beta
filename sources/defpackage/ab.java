package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class ab extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(android.view.View r27, defpackage.hdc r28, boolean r29, defpackage.qec r30, defpackage.vec r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ab.b(android.view.View, hdc, boolean, qec, vec):void");
    }

    @Override
    public final boolean c(hdc hdcVar, hdc hdcVar2) {
        if (hdcVar.I == hdcVar2.I && TextUtils.equals(hdcVar.n, hdcVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new bb(context, atbVar);
    }

    @Override
    public final boolean e(hdc hdcVar, hdc hdcVar2) {
        if (hdcVar.I == hdcVar2.I && TextUtils.isEmpty(hdcVar.n) == TextUtils.isEmpty(hdcVar2.n)) {
            return true;
        }
        return false;
    }
}
