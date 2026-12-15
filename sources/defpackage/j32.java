package defpackage;

import android.content.Context;
import android.view.View;
public final class j32 extends jic {
    static {
        jic.h(new jic());
    }

    public static kic i(CharSequence charSequence, String str) {
        kic M = kic.M(j32.class);
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        k32 k32Var = (k32) view;
        CharSequence charSequence = kicVar.m;
        CharSequence charSequence2 = kicVar.n;
        k32Var.b.setText(charSequence);
        k32Var.c.setText(charSequence2);
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new k32(context, cybVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
