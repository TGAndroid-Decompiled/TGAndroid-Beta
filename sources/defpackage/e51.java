package defpackage;

import android.content.Context;
import android.text.Editable;
public final class e51 extends iv3 {
    public final byte F;
    public final g51 G;

    public e51(g51 g51Var, Context context, String str, int i, wqb wqbVar, byte b) {
        super(context, str, false, false, i, wqbVar);
        this.F = b;
        switch (b) {
            case 1:
                this.G = g51Var;
                super(context, str, true, false, i, wqbVar);
                return;
            default:
                this.G = g51Var;
                return;
        }
    }

    @Override
    public final void a(boolean z) {
        wa waVar;
        wa waVar2;
        byte b = this.F;
        g51 g51Var = this.G;
        switch (b) {
            case 0:
                if (z && (waVar = g51Var.a) != null) {
                    waVar.A0(2);
                    return;
                }
                return;
            default:
                if (z && (waVar2 = g51Var.a) != null) {
                    waVar2.A0(3);
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(Editable editable) {
        byte b = this.F;
        g51 g51Var = this.G;
        switch (b) {
            case 0:
                g51Var.n.c(g51Var.s.getText().toString(), g51Var.w.getText().toString());
                g51Var.g0(true);
                return;
            default:
                g51Var.n.c(g51Var.s.getText().toString(), g51Var.w.getText().toString());
                g51Var.g0(true);
                return;
        }
    }
}
