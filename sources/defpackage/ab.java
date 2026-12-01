package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class ab extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(android.view.View r27, defpackage.fdc r28, boolean r29, defpackage.oec r30, defpackage.tec r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ab.b(android.view.View, fdc, boolean, oec, tec):void");
    }

    @Override
    public final boolean c(fdc fdcVar, fdc fdcVar2) {
        if (fdcVar.I == fdcVar2.I && TextUtils.equals(fdcVar.n, fdcVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new bb(context, ysbVar);
    }

    @Override
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        if (fdcVar.I == fdcVar2.I && TextUtils.isEmpty(fdcVar.n) == TextUtils.isEmpty(fdcVar2.n)) {
            return true;
        }
        return false;
    }
}
