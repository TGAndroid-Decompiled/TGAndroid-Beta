package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class eb extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(android.view.View r27, defpackage.zhc r28, boolean r29, defpackage.kjc r30, defpackage.pjc r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eb.b(android.view.View, zhc, boolean, kjc, pjc):void");
    }

    @Override
    public final boolean c(zhc zhcVar, zhc zhcVar2) {
        if (zhcVar.I == zhcVar2.I && TextUtils.equals(zhcVar.n, zhcVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new fb(context, rxbVar);
    }

    @Override
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        if (zhcVar.I == zhcVar2.I && TextUtils.isEmpty(zhcVar.n) == TextUtils.isEmpty(zhcVar2.n)) {
            return true;
        }
        return false;
    }
}
