package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class apa implements Runnable {
    public final byte a = 0;
    public final nsa b;
    public final rxb c;
    public final xa7 d;
    public final int e;

    public apa(nsa nsaVar, rxb rxbVar, int i, xa7 xa7Var) {
        this.b = nsaVar;
        this.c = rxbVar;
        this.e = i;
        this.d = xa7Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                de[] deVarArr = {new de(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = nga.B(i).v0(this.d, null, new gj0(deVarArr, (byte) 10));
                if (v0 != 0) {
                    bm.g3(new fpa(deVarArr, i, v0, (byte) 0), 500L);
                    return;
                }
                return;
            default:
                nsa nsaVar = this.b;
                Context context = nsaVar.getContext();
                rxb rxbVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, context);
                de deVar = alertDialog$Builder.a;
                deVar.N0 = false;
                xa7 xa7Var = this.d;
                if (xa7Var.d4()) {
                    deVar.S = fi6.M0(2131744384, null);
                    deVar.U = fi6.M0(2131744385, null);
                } else {
                    deVar.S = fi6.M0(2131744389, null);
                    deVar.U = fi6.M0(2131744390, null);
                }
                alertDialog$Builder.j(fi6.M0(2131744401, null), new ao(nsaVar, rxbVar, xa7Var, this.e, (byte) 10));
                zs8.z(null, 2131752564, alertDialog$Builder, null);
                return;
        }
    }

    public apa(nsa nsaVar, rxb rxbVar, xa7 xa7Var, int i) {
        this.b = nsaVar;
        this.c = rxbVar;
        this.d = xa7Var;
        this.e = i;
    }
}
