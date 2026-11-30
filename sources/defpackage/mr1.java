package defpackage;

import android.content.Context;
public final class mr1 extends be2 {
    public final cv1 f;

    public mr1(cv1 cv1Var, Context context) {
        super(context);
        this.f = cv1Var;
    }

    @Override
    public final void a(boolean z) {
        cv1 cv1Var = this.f;
        cv1Var.E5();
        cv1Var.C5();
        cv1Var.F5();
        cv1Var.G5();
        is1 is1Var = cv1Var.Nb;
        if (is1Var != null) {
            is1Var.setTranslationY(cv1Var.U9 + getCurrentHeight());
        }
        if (z) {
            cv1Var.ba = true;
            cv1Var.Qc();
            return;
        }
        cv1Var.N7();
    }
}
