package defpackage;

import android.content.Context;
import android.view.View;
public final class nh1 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        oh1 oh1Var = (oh1) view;
        CharSequence charSequence = cecVar.m;
        CharSequence charSequence2 = cecVar.n;
        oh1Var.setText(charSequence);
        oh1Var.r.setText(charSequence2);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new oh1(context, stbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
