package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class eb extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(android.view.View r27, defpackage.yrc r28, boolean r29, defpackage.jtc r30, defpackage.ptc r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eb.b(android.view.View, yrc, boolean, jtc, ptc):void");
    }

    @Override
    public final boolean c(yrc yrcVar, yrc yrcVar2) {
        if (yrcVar.I == yrcVar2.I && TextUtils.equals(yrcVar.n, yrcVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new fb(context, z6cVar);
    }

    @Override
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        if (yrcVar.I == yrcVar2.I && TextUtils.isEmpty(yrcVar.n) == TextUtils.isEmpty(yrcVar2.n)) {
            return true;
        }
        return false;
    }
}
