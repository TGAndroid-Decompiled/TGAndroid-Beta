package defpackage;

import android.view.View;
public final class pm8 implements View.OnClickListener {
    public final byte a;
    public final qm8 b;
    public final Runnable c;

    public pm8(qm8 qm8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = qm8Var;
        this.c = runnable;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        qm8 qm8Var = this.b;
        switch (b) {
            case 0:
                hva hvaVar = qm8Var.d;
                if (hvaVar.I) {
                    qm8Var.I = runnable;
                    hvaVar.a(true);
                    return;
                }
                return;
            default:
                hva hvaVar2 = qm8Var.d;
                if (hvaVar2.I) {
                    qm8Var.I = runnable;
                    hvaVar2.a(true);
                    return;
                }
                return;
        }
    }
}
