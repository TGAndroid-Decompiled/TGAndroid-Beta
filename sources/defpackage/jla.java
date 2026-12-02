package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class jla implements Runnable {
    public final byte a = 0;
    public final uoa b;
    public final stb c;
    public final t87 d;
    public final int e;

    public jla(uoa uoaVar, stb stbVar, int i, t87 t87Var) {
        this.b = uoaVar;
        this.c = stbVar;
        this.e = i;
        this.d = t87Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                pd[] pdVarArr = {new pd(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = dda.B(i).v0(this.d, null, new ui0(pdVarArr, (byte) 10));
                if (v0 != 0) {
                    ol.e3(new mla(pdVarArr, i, v0, (byte) 0), 500L);
                    return;
                }
                return;
            default:
                uoa uoaVar = this.b;
                Context context = uoaVar.getContext();
                stb stbVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
                pd pdVar = alertDialog$Builder.a;
                pdVar.Q0 = false;
                t87 t87Var = this.d;
                if (t87Var.b4()) {
                    pdVar.S = pf6.M0(2131744467, null);
                    pdVar.U = pf6.M0(2131744468, null);
                } else {
                    pdVar.S = pf6.M0(2131744472, null);
                    pdVar.U = pf6.M0(2131744473, null);
                }
                alertDialog$Builder.j(pf6.M0(2131744484, null), new mn(uoaVar, stbVar, t87Var, this.e, (byte) 10));
                op8.y(null, 2131752562, alertDialog$Builder, null);
                return;
        }
    }

    public jla(uoa uoaVar, stb stbVar, t87 t87Var, int i) {
        this.b = uoaVar;
        this.c = stbVar;
        this.d = t87Var;
        this.e = i;
    }
}
