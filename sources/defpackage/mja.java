package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class mja implements Runnable {
    public final byte a = 0;
    public final tla b;
    public final wue c;
    public final z77 d;
    public final int e;

    public mja(tla tlaVar, wue wueVar, int i, z77 z77Var) {
        this.b = tlaVar;
        this.c = wueVar;
        this.e = i;
        this.d = z77Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                bf[] bfVarArr = {new bf(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = hba.B(i).v0(this.d, null, new qj0(bfVarArr, (byte) 10));
                if (v0 != 0) {
                    pm.i3(new qja(bfVarArr, i, v0, (byte) 0), 500L);
                    return;
                }
                return;
            default:
                tla tlaVar = this.b;
                Context context = tlaVar.getContext();
                wue wueVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
                bf bfVar = alertDialog$Builder.a;
                bfVar.Q0 = false;
                z77 z77Var = this.d;
                if (z77Var.p4()) {
                    bfVar.V = rf6.M0(2131744242, null);
                    bfVar.X = rf6.M0(2131744243, null);
                } else {
                    bfVar.V = rf6.M0(2131744247, null);
                    bfVar.X = rf6.M0(2131744248, null);
                }
                alertDialog$Builder.j(rf6.M0(2131744259, null), new po(tlaVar, wueVar, z77Var, this.e, (byte) 10));
                qp8.z(null, 2131752532, alertDialog$Builder, null);
                return;
        }
    }

    public mja(tla tlaVar, wue wueVar, z77 z77Var, int i) {
        this.b = tlaVar;
        this.c = wueVar;
        this.d = z77Var;
        this.e = i;
    }
}
