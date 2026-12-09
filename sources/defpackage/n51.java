package defpackage;

import android.content.Context;
import android.text.Editable;
public final class n51 extends lw3 {
    public final byte F;
    public final p51 G;

    public n51(p51 p51Var, Context context, String str, int i, iwb iwbVar, byte b) {
        super(context, str, false, false, i, iwbVar);
        this.F = b;
        switch (b) {
            case 1:
                this.G = p51Var;
                super(context, str, true, false, i, iwbVar);
                return;
            default:
                this.G = p51Var;
                return;
        }
    }

    @Override
    public final void a(boolean z) {
        za zaVar;
        za zaVar2;
        byte b = this.F;
        p51 p51Var = this.G;
        switch (b) {
            case 0:
                if (z && (zaVar = p51Var.a) != null) {
                    zaVar.C0(2);
                    return;
                }
                return;
            default:
                if (z && (zaVar2 = p51Var.a) != null) {
                    zaVar2.C0(3);
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(Editable editable) {
        byte b = this.F;
        p51 p51Var = this.G;
        switch (b) {
            case 0:
                p51Var.n.c(p51Var.s.getText().toString(), p51Var.w.getText().toString());
                p51Var.g0(true);
                return;
            default:
                p51Var.n.c(p51Var.s.getText().toString(), p51Var.w.getText().toString());
                p51Var.g0(true);
                return;
        }
    }
}
