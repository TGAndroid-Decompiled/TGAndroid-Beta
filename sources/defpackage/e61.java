package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
public final class e61 extends nz3 {
    public final byte I;
    public final e J;

    public e61(g61 g61Var, Context context, String str, int i, f6c f6cVar, byte b) {
        super(context, str, false, false, i, f6cVar);
        this.I = b;
        switch (b) {
            case 1:
                this.J = g61Var;
                super(context, str, true, false, i, f6cVar);
                return;
            default:
                this.J = g61Var;
                return;
        }
    }

    @Override
    public final void a(boolean z) {
        za zaVar;
        za zaVar2;
        byte b = this.I;
        e eVar = this.J;
        switch (b) {
            case 0:
                if (z && (zaVar = ((g61) eVar).a) != null) {
                    zaVar.E0(2);
                    return;
                }
                return;
            case 1:
                if (z && (zaVar2 = ((g61) eVar).a) != null) {
                    zaVar2.E0(3);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void b(Editable editable) {
        e61 e61Var;
        byte b = this.I;
        e eVar = this.J;
        switch (b) {
            case 0:
                g61 g61Var = (g61) eVar;
                g61Var.n.c(g61Var.s.getText().toString(), g61Var.w.getText().toString());
                g61Var.n0(true);
                return;
            case 1:
                g61 g61Var2 = (g61) eVar;
                g61Var2.n.c(g61Var2.s.getText().toString(), g61Var2.w.getText().toString());
                g61Var2.n0(true);
                return;
            default:
                pg1 pg1Var = (pg1) eVar;
                c3b c3bVar = pg1Var.c;
                if (c3bVar != null && (e61Var = pg1Var.a) != null) {
                    c3bVar.a(!TextUtils.isEmpty(e61Var.getText()), true);
                    return;
                }
                return;
        }
    }

    public e61(pg1 pg1Var, Context context, String str, f6c f6cVar) {
        super(context, str, false, false, -1, f6cVar);
        this.I = (byte) 2;
        this.J = pg1Var;
    }
}
