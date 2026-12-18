package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class eb extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(android.view.View r27, defpackage.zqc r28, boolean r29, defpackage.ksc r30, defpackage.qsc r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eb.b(android.view.View, zqc, boolean, ksc, qsc):void");
    }

    @Override
    public final boolean c(zqc zqcVar, zqc zqcVar2) {
        if (zqcVar.I == zqcVar2.I && TextUtils.equals(zqcVar.n, zqcVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new fb(context, f6cVar);
    }

    @Override
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        if (zqcVar.I == zqcVar2.I && TextUtils.isEmpty(zqcVar.n) == TextUtils.isEmpty(zqcVar2.n)) {
            return true;
        }
        return false;
    }
}
