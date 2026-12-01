package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class pka implements Runnable {
    public final byte a = 0;
    public final coa b;
    public final vsb c;
    public final z77 d;
    public final int e;

    public pka(coa coaVar, vsb vsbVar, int i, z77 z77Var) {
        this.b = coaVar;
        this.c = vsbVar;
        this.e = i;
        this.d = z77Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                hd[] hdVarArr = {new hd(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = kca.B(i).v0(this.d, null, new hi0(hdVarArr, (byte) 10));
                if (v0 != 0) {
                    gl.e3(new tka(hdVarArr, i, v0, (byte) 0), 500L);
                    return;
                }
                return;
            default:
                coa coaVar = this.b;
                Context context = coaVar.getContext();
                vsb vsbVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, vsbVar, context);
                hd hdVar = alertDialog$Builder.a;
                hdVar.Q0 = false;
                z77 z77Var = this.d;
                if (z77Var.b4()) {
                    hdVar.S = ue6.M0(2131744473, null);
                    hdVar.U = ue6.M0(2131744474, null);
                } else {
                    hdVar.S = ue6.M0(2131744478, null);
                    hdVar.U = ue6.M0(2131744479, null);
                }
                alertDialog$Builder.j(ue6.M0(2131744490, null), new zm(coaVar, vsbVar, z77Var, this.e, (byte) 10));
                vo8.y(null, 2131752562, alertDialog$Builder, null);
                return;
        }
    }

    public pka(coa coaVar, vsb vsbVar, z77 z77Var, int i) {
        this.b = coaVar;
        this.c = vsbVar;
        this.d = z77Var;
        this.e = i;
    }
}
