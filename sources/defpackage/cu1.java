package defpackage;

import android.content.Context;
public final class cu1 extends xh2 {
    public final rx1 f;

    public cu1(rx1 rx1Var, Context context) {
        super(context);
        this.f = rx1Var;
    }

    @Override
    public final void a(boolean z) {
        rx1 rx1Var = this.f;
        rx1Var.M5();
        rx1Var.K5();
        rx1Var.N5();
        rx1Var.O5();
        wu1 wu1Var = rx1Var.fc;
        if (wu1Var != null) {
            wu1Var.setTranslationY(rx1Var.ca + getCurrentHeight());
        }
        if (z) {
            rx1Var.ma = true;
            rx1Var.hd();
            return;
        }
        rx1Var.W7();
    }
}
