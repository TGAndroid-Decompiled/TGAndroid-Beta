package defpackage;

import android.content.Context;
import android.text.Editable;
public final class v51 extends px3 {
    public final byte I;
    public final x51 J;

    public v51(x51 x51Var, Context context, String str, int i, wie wieVar, byte b) {
        super(context, str, false, false, i, wieVar);
        this.I = b;
        switch (b) {
            case 1:
                this.J = x51Var;
                super(context, str, true, false, i, wieVar);
                return;
            default:
                this.J = x51Var;
                return;
        }
    }

    @Override
    public final void a(boolean z) {
        xa xaVar;
        xa xaVar2;
        byte b = this.I;
        x51 x51Var = this.J;
        switch (b) {
            case 0:
                if (z && (xaVar = x51Var.a) != null) {
                    xaVar.E0(2);
                    return;
                }
                return;
            default:
                if (z && (xaVar2 = x51Var.a) != null) {
                    xaVar2.E0(3);
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(Editable editable) {
        byte b = this.I;
        x51 x51Var = this.J;
        switch (b) {
            case 0:
                x51Var.n.c(x51Var.s.getText().toString(), x51Var.w.getText().toString());
                x51Var.o0(true);
                return;
            default:
                x51Var.n.c(x51Var.s.getText().toString(), x51Var.w.getText().toString());
                x51Var.o0(true);
                return;
        }
    }
}
