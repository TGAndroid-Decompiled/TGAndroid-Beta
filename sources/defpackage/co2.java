package defpackage;

import android.content.Context;
import android.view.View;
public final class co2 extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        view.requestLayout();
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        do2 do2Var = new do2(context, cybVar, (byte) 0);
        do2Var.setIsSingleCell(true);
        do2Var.setViewType(35);
        return do2Var;
    }

    @Override
    public final boolean e(kic kicVar, kic kicVar2) {
        if (kicVar.d == kicVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
