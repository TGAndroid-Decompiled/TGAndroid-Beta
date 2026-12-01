package defpackage;

import android.content.Context;
import android.text.Editable;
public final class q41 extends hv3 {
    public final byte F;
    public final s41 G;

    public q41(s41 s41Var, Context context, String str, int i, atb atbVar, byte b) {
        super(context, str, false, false, i, atbVar);
        this.F = b;
        switch (b) {
            case 1:
                this.G = s41Var;
                super(context, str, true, false, i, atbVar);
                return;
            default:
                this.G = s41Var;
                return;
        }
    }

    @Override
    public final void a(boolean z) {
        va vaVar;
        va vaVar2;
        byte b = this.F;
        s41 s41Var = this.G;
        switch (b) {
            case 0:
                if (z && (vaVar = s41Var.a) != null) {
                    vaVar.C0(2);
                    return;
                }
                return;
            default:
                if (z && (vaVar2 = s41Var.a) != null) {
                    vaVar2.C0(3);
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(Editable editable) {
        byte b = this.F;
        s41 s41Var = this.G;
        switch (b) {
            case 0:
                s41Var.n.c(s41Var.s.getText().toString(), s41Var.w.getText().toString());
                s41Var.g0(true);
                return;
            default:
                s41Var.n.c(s41Var.s.getText().toString(), s41Var.w.getText().toString());
                s41Var.g0(true);
                return;
        }
    }
}
