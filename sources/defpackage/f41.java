package defpackage;

import android.content.Context;
import android.text.Editable;
public final class f41 extends nu3 {
    public final byte F;
    public final h41 G;

    public f41(h41 h41Var, Context context, String str, int i, trb trbVar, byte b) {
        super(context, str, false, false, i, trbVar);
        this.F = b;
        switch (b) {
            case 1:
                this.G = h41Var;
                super(context, str, true, false, i, trbVar);
                return;
            default:
                this.G = h41Var;
                return;
        }
    }

    @Override
    public final void a(boolean z) {
        wa waVar;
        wa waVar2;
        byte b = this.F;
        h41 h41Var = this.G;
        switch (b) {
            case 0:
                if (z && (waVar = h41Var.a) != null) {
                    waVar.B0(2);
                    return;
                }
                return;
            default:
                if (z && (waVar2 = h41Var.a) != null) {
                    waVar2.B0(3);
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(Editable editable) {
        byte b = this.F;
        h41 h41Var = this.G;
        switch (b) {
            case 0:
                h41Var.n.c(h41Var.s.getText().toString(), h41Var.w.getText().toString());
                h41Var.f0(true);
                return;
            default:
                h41Var.n.c(h41Var.s.getText().toString(), h41Var.w.getText().toString());
                h41Var.f0(true);
                return;
        }
    }
}
