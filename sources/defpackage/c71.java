package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
public final class c71 extends t04 {
    public final byte I;
    public final e J;

    public c71(e71 e71Var, Context context, String str, int i, z6c z6cVar, byte b) {
        super(context, str, false, false, i, z6cVar);
        this.I = b;
        switch (b) {
            case 1:
                this.J = e71Var;
                super(context, str, true, false, i, z6cVar);
                return;
            default:
                this.J = e71Var;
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
                if (z && (zaVar = ((e71) eVar).a) != null) {
                    zaVar.E0(2);
                    return;
                }
                return;
            case 1:
                if (z && (zaVar2 = ((e71) eVar).a) != null) {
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
        c71 c71Var;
        byte b = this.I;
        e eVar = this.J;
        switch (b) {
            case 0:
                e71 e71Var = (e71) eVar;
                e71Var.n.c(e71Var.s.getText().toString(), e71Var.w.getText().toString());
                e71Var.n0(true);
                return;
            case 1:
                e71 e71Var2 = (e71) eVar;
                e71Var2.n.c(e71Var2.s.getText().toString(), e71Var2.w.getText().toString());
                e71Var2.n0(true);
                return;
            default:
                lh1 lh1Var = (lh1) eVar;
                y3b y3bVar = lh1Var.c;
                if (y3bVar != null && (c71Var = lh1Var.a) != null) {
                    y3bVar.a(!TextUtils.isEmpty(c71Var.getText()), true);
                    return;
                }
                return;
        }
    }

    public c71(lh1 lh1Var, Context context, String str, z6c z6cVar) {
        super(context, str, false, false, -1, z6cVar);
        this.I = (byte) 2;
        this.J = lh1Var;
    }
}
