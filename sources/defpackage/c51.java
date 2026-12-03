package defpackage;

import android.content.Context;
import android.text.Editable;
public final class c51 extends bw3 {
    public final byte F;
    public final e51 G;

    public c51(e51 e51Var, Context context, String str, int i, rtb rtbVar, byte b) {
        super(context, str, false, false, i, rtbVar);
        this.F = b;
        switch (b) {
            case 1:
                this.G = e51Var;
                super(context, str, true, false, i, rtbVar);
                return;
            default:
                this.G = e51Var;
                return;
        }
    }

    @Override
    public final void a(boolean z) {
        wa waVar;
        wa waVar2;
        byte b = this.F;
        e51 e51Var = this.G;
        switch (b) {
            case 0:
                if (z && (waVar = e51Var.a) != null) {
                    waVar.C0(2);
                    return;
                }
                return;
            default:
                if (z && (waVar2 = e51Var.a) != null) {
                    waVar2.C0(3);
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(Editable editable) {
        byte b = this.F;
        e51 e51Var = this.G;
        switch (b) {
            case 0:
                e51Var.n.c(e51Var.s.getText().toString(), e51Var.w.getText().toString());
                e51Var.g0(true);
                return;
            default:
                e51Var.n.c(e51Var.s.getText().toString(), e51Var.w.getText().toString());
                e51Var.g0(true);
                return;
        }
    }
}
