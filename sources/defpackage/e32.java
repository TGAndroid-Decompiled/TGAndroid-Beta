package defpackage;

import android.content.Context;
import android.view.View;
public final class e32 extends bec {
    static {
        bec.h(new bec());
    }

    public static cec i(CharSequence charSequence, String str) {
        cec L = cec.L(e32.class);
        L.m = str;
        L.n = charSequence;
        return L;
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        f32 f32Var = (f32) view;
        CharSequence charSequence = cecVar.m;
        CharSequence charSequence2 = cecVar.n;
        f32Var.b.setText(charSequence);
        f32Var.c.setText(charSequence2);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new f32(context, stbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
