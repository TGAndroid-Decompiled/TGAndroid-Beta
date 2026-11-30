package defpackage;

import android.content.Context;
import android.text.Editable;
public final class f41 extends ju3 {
    public final byte F;
    public final h41 G;

    public f41(h41 h41Var, Context context, String str, int i, kqb kqbVar, byte b) {
        super(context, str, false, false, i, kqbVar);
        this.F = b;
        switch (b) {
            case 1:
                this.G = h41Var;
                super(context, str, true, false, i, kqbVar);
                return;
            default:
                this.G = h41Var;
                return;
        }
    }

    @Override
    public final void a(boolean z) {
        va vaVar;
        va vaVar2;
        byte b = this.F;
        h41 h41Var = this.G;
        switch (b) {
            case 0:
                if (z && (vaVar = h41Var.a) != null) {
                    vaVar.B0(2);
                    return;
                }
                return;
            default:
                if (z && (vaVar2 = h41Var.a) != null) {
                    vaVar2.B0(3);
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
                h41Var.e0(true);
                return;
            default:
                h41Var.n.c(h41Var.s.getText().toString(), h41Var.w.getText().toString());
                h41Var.e0(true);
                return;
        }
    }
}
