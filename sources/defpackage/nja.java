package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class nja implements Runnable {
    public final byte a = 0;
    public final yma b;
    public final trb c;
    public final a77 d;
    public final int e;

    public nja(yma ymaVar, trb trbVar, int i, a77 a77Var) {
        this.b = ymaVar;
        this.c = trbVar;
        this.e = i;
        this.d = a77Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                id[] idVarArr = {new id(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = kba.B(i).v0(this.d, null, new xh0(idVarArr, (byte) 10));
                if (v0 != 0) {
                    hl.e3(new rja(idVarArr, i, v0, (byte) 0), 500L);
                    return;
                }
                return;
            default:
                yma ymaVar = this.b;
                Context context = ymaVar.getContext();
                trb trbVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
                id idVar = alertDialog$Builder.a;
                idVar.Q0 = false;
                a77 a77Var = this.d;
                if (a77Var.b4()) {
                    idVar.S = xd6.M0(2131744473, null);
                    idVar.U = xd6.M0(2131744474, null);
                } else {
                    idVar.S = xd6.M0(2131744478, null);
                    idVar.U = xd6.M0(2131744479, null);
                }
                alertDialog$Builder.j(xd6.M0(2131744490, null), new an(ymaVar, trbVar, a77Var, this.e, (byte) 10));
                tn8.y(null, 2131752562, alertDialog$Builder, null);
                return;
        }
    }

    public nja(yma ymaVar, trb trbVar, a77 a77Var, int i) {
        this.b = ymaVar;
        this.c = trbVar;
        this.d = a77Var;
        this.e = i;
    }
}
