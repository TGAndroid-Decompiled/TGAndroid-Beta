package defpackage;

import android.content.Context;
import android.view.View;
public final class j32 extends hic {
    static {
        hic.h(new hic());
    }

    public static iic i(CharSequence charSequence, String str) {
        iic M = iic.M(j32.class);
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        k32 k32Var = (k32) view;
        CharSequence charSequence = iicVar.m;
        CharSequence charSequence2 = iicVar.n;
        k32Var.b.setText(charSequence);
        k32Var.c.setText(charSequence2);
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new k32(context, aybVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
