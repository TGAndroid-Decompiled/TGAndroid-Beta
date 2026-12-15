package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class eb extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(android.view.View r27, defpackage.kic r28, boolean r29, defpackage.vjc r30, defpackage.akc r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eb.b(android.view.View, kic, boolean, vjc, akc):void");
    }

    @Override
    public final boolean c(kic kicVar, kic kicVar2) {
        if (kicVar.I == kicVar2.I && TextUtils.equals(kicVar.n, kicVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new fb(context, cybVar);
    }

    @Override
    public final boolean e(kic kicVar, kic kicVar2) {
        if (kicVar.I == kicVar2.I && TextUtils.isEmpty(kicVar.n) == TextUtils.isEmpty(kicVar2.n)) {
            return true;
        }
        return false;
    }
}
