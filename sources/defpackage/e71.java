package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
public final class e71 extends v04 {
    public final byte I;
    public final e J;

    public e71(g71 g71Var, Context context, String str, int i, h8c h8cVar, byte b) {
        super(context, str, false, false, i, h8cVar);
        this.I = b;
        switch (b) {
            case 1:
                this.J = g71Var;
                super(context, str, true, false, i, h8cVar);
                return;
            default:
                this.J = g71Var;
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
                if (z && (zaVar = ((g71) eVar).a) != null) {
                    zaVar.E0(2);
                    return;
                }
                return;
            case 1:
                if (z && (zaVar2 = ((g71) eVar).a) != null) {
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
        e71 e71Var;
        byte b = this.I;
        e eVar = this.J;
        switch (b) {
            case 0:
                g71 g71Var = (g71) eVar;
                g71Var.n.c(g71Var.s.getText().toString(), g71Var.w.getText().toString());
                g71Var.n0(true);
                return;
            case 1:
                g71 g71Var2 = (g71) eVar;
                g71Var2.n.c(g71Var2.s.getText().toString(), g71Var2.w.getText().toString());
                g71Var2.n0(true);
                return;
            default:
                nh1 nh1Var = (nh1) eVar;
                y4b y4bVar = nh1Var.c;
                if (y4bVar != null && (e71Var = nh1Var.a) != null) {
                    y4bVar.a(!TextUtils.isEmpty(e71Var.getText()), true);
                    return;
                }
                return;
        }
    }

    public e71(nh1 nh1Var, Context context, String str, h8c h8cVar) {
        super(context, str, false, false, -1, h8cVar);
        this.I = (byte) 2;
        this.J = nh1Var;
    }
}
