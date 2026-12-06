package defpackage;

import android.content.Context;
import android.text.Editable;
public final class i51 extends hw3 {
    public final byte F;
    public final k51 G;

    public i51(k51 k51Var, Context context, String str, int i, nvb nvbVar, byte b) {
        super(context, str, false, false, i, nvbVar);
        this.F = b;
        switch (b) {
            case 1:
                this.G = k51Var;
                super(context, str, true, false, i, nvbVar);
                return;
            default:
                this.G = k51Var;
                return;
        }
    }

    @Override
    public final void a(boolean z) {
        ya yaVar;
        ya yaVar2;
        byte b = this.F;
        k51 k51Var = this.G;
        switch (b) {
            case 0:
                if (z && (yaVar = k51Var.a) != null) {
                    yaVar.C0(2);
                    return;
                }
                return;
            default:
                if (z && (yaVar2 = k51Var.a) != null) {
                    yaVar2.C0(3);
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(Editable editable) {
        byte b = this.F;
        k51 k51Var = this.G;
        switch (b) {
            case 0:
                k51Var.n.c(k51Var.s.getText().toString(), k51Var.w.getText().toString());
                k51Var.g0(true);
                return;
            default:
                k51Var.n.c(k51Var.s.getText().toString(), k51Var.w.getText().toString());
                k51Var.g0(true);
                return;
        }
    }
}
