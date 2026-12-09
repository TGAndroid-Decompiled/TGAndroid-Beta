package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class eb extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(android.view.View r27, defpackage.sgc r28, boolean r29, defpackage.bic r30, defpackage.gic r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eb.b(android.view.View, sgc, boolean, bic, gic):void");
    }

    @Override
    public final boolean c(sgc sgcVar, sgc sgcVar2) {
        if (sgcVar.I == sgcVar2.I && TextUtils.equals(sgcVar.n, sgcVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new fb(context, iwbVar);
    }

    @Override
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        if (sgcVar.I == sgcVar2.I && TextUtils.isEmpty(sgcVar.n) == TextUtils.isEmpty(sgcVar2.n)) {
            return true;
        }
        return false;
    }
}
