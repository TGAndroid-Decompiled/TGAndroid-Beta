package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class eb extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(android.view.View r27, defpackage.htc r28, boolean r29, defpackage.suc r30, defpackage.yuc r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eb.b(android.view.View, htc, boolean, suc, yuc):void");
    }

    @Override
    public final boolean c(htc htcVar, htc htcVar2) {
        if (htcVar.I == htcVar2.I && TextUtils.equals(htcVar.n, htcVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new fb(context, h8cVar);
    }

    @Override
    public final boolean e(htc htcVar, htc htcVar2) {
        if (htcVar.I == htcVar2.I && TextUtils.isEmpty(htcVar.n) == TextUtils.isEmpty(htcVar2.n)) {
            return true;
        }
        return false;
    }
}
