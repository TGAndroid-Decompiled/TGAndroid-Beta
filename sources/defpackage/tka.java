package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class tka implements Runnable {
    public final byte a = 0;
    public final foa b;
    public final atb c;
    public final z77 d;
    public final int e;

    public tka(foa foaVar, atb atbVar, int i, z77 z77Var) {
        this.b = foaVar;
        this.c = atbVar;
        this.e = i;
        this.d = z77Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                hd[] hdVarArr = {new hd(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = oca.B(i).v0(this.d, null, new hi0(hdVarArr, (byte) 10));
                if (v0 != 0) {
                    gl.e3(new xka(hdVarArr, i, v0, (byte) 0), 500L);
                    return;
                }
                return;
            default:
                foa foaVar = this.b;
                Context context = foaVar.getContext();
                atb atbVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
                hd hdVar = alertDialog$Builder.a;
                hdVar.Q0 = false;
                z77 z77Var = this.d;
                if (z77Var.b4()) {
                    hdVar.S = ue6.M0(2131744468, null);
                    hdVar.U = ue6.M0(2131744469, null);
                } else {
                    hdVar.S = ue6.M0(2131744473, null);
                    hdVar.U = ue6.M0(2131744474, null);
                }
                alertDialog$Builder.j(ue6.M0(2131744485, null), new zm(foaVar, atbVar, z77Var, this.e, (byte) 10));
                zo8.y(null, 2131752562, alertDialog$Builder, null);
                return;
        }
    }

    public tka(foa foaVar, atb atbVar, z77 z77Var, int i) {
        this.b = foaVar;
        this.c = atbVar;
        this.d = z77Var;
        this.e = i;
    }
}
