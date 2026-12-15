package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class gpa implements Runnable {
    public final byte a = 0;
    public final tsa b;
    public final cyb c;
    public final db7 d;
    public final int e;

    public gpa(tsa tsaVar, cyb cybVar, int i, db7 db7Var) {
        this.b = tsaVar;
        this.c = cybVar;
        this.e = i;
        this.d = db7Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                de[] deVarArr = {new de(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = tga.B(i).v0(this.d, null, new gj0(deVarArr, (byte) 10));
                if (v0 != 0) {
                    bm.g3(new lpa(deVarArr, i, v0, (byte) 0), 500L);
                    return;
                }
                return;
            default:
                tsa tsaVar = this.b;
                Context context = tsaVar.getContext();
                cyb cybVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cybVar, context);
                de deVar = alertDialog$Builder.a;
                deVar.N0 = false;
                db7 db7Var = this.d;
                if (db7Var.d4()) {
                    deVar.S = ki6.M0(2131744384, null);
                    deVar.U = ki6.M0(2131744385, null);
                } else {
                    deVar.S = ki6.M0(2131744389, null);
                    deVar.U = ki6.M0(2131744390, null);
                }
                alertDialog$Builder.j(ki6.M0(2131744401, null), new ao(tsaVar, cybVar, db7Var, this.e, (byte) 10));
                ft8.z(null, 2131752564, alertDialog$Builder, null);
                return;
        }
    }

    public gpa(tsa tsaVar, cyb cybVar, db7 db7Var, int i) {
        this.b = tsaVar;
        this.c = cybVar;
        this.d = db7Var;
        this.e = i;
    }
}
