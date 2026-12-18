package defpackage;

import android.content.Context;
import android.view.View;
public final class ri1 extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        si1 si1Var = (si1) view;
        CharSequence charSequence = zqcVar.m;
        CharSequence charSequence2 = zqcVar.n;
        si1Var.setText(charSequence);
        si1Var.r.setText(charSequence2);
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new si1(context, f6cVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
