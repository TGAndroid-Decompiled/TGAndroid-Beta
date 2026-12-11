package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class rna implements Runnable {
    public final byte a = 0;
    public final era b;
    public final ewb c;
    public final ca7 d;
    public final int e;

    public rna(era eraVar, ewb ewbVar, int i, ca7 ca7Var) {
        this.b = eraVar;
        this.c = ewbVar;
        this.e = i;
        this.d = ca7Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ce[] ceVarArr = {new ce(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = ifa.B(i).v0(this.d, null, new gj0(ceVarArr, (byte) 10));
                if (v0 != 0) {
                    am.g3(new xna(ceVarArr, i, v0, (byte) 0), 500L);
                    return;
                }
                return;
            default:
                era eraVar = this.b;
                Context context = eraVar.getContext();
                ewb ewbVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
                ce ceVar = alertDialog$Builder.a;
                ceVar.N0 = false;
                ca7 ca7Var = this.d;
                if (ca7Var.c4()) {
                    ceVar.S = jh6.M0(2131744400, null);
                    ceVar.U = jh6.M0(2131744401, null);
                } else {
                    ceVar.S = jh6.M0(2131744405, null);
                    ceVar.U = jh6.M0(2131744406, null);
                }
                alertDialog$Builder.j(jh6.M0(2131744417, null), new zn(eraVar, ewbVar, ca7Var, this.e, (byte) 10));
                zr8.y(null, 2131752564, alertDialog$Builder, null);
                return;
        }
    }

    public rna(era eraVar, ewb ewbVar, ca7 ca7Var, int i) {
        this.b = eraVar;
        this.c = ewbVar;
        this.d = ca7Var;
        this.e = i;
    }
}
