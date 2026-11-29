package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class oia implements Runnable {
    public final byte a = 0;
    public final zla b;
    public final wqb c;
    public final s67 d;
    public final int e;

    public oia(zla zlaVar, wqb wqbVar, int i, s67 s67Var) {
        this.b = zlaVar;
        this.c = wqbVar;
        this.e = i;
        this.d = s67Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ie[] ieVarArr = {new ie(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = jaa.B(i).v0(this.d, null, new xi0(ieVarArr, (byte) 10));
                if (v0 != 0) {
                    hm.d3(new sia(ieVarArr, i, v0, (byte) 0), 500L);
                    return;
                }
                return;
            default:
                zla zlaVar = this.b;
                Context context = zlaVar.getContext();
                wqb wqbVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
                ie ieVar = alertDialog$Builder.a;
                ieVar.Q0 = false;
                s67 s67Var = this.d;
                if (s67Var.b4()) {
                    ieVar.S = nd6.M0(2131744449, null);
                    ieVar.U = nd6.M0(2131744450, null);
                } else {
                    ieVar.S = nd6.M0(2131744454, null);
                    ieVar.U = nd6.M0(2131744455, null);
                }
                alertDialog$Builder.j(nd6.M0(2131744466, null), new ao(zlaVar, wqbVar, s67Var, this.e, (byte) 10));
                um8.y(null, 2131752538, alertDialog$Builder, null);
                return;
        }
    }

    public oia(zla zlaVar, wqb wqbVar, s67 s67Var, int i) {
        this.b = zlaVar;
        this.c = wqbVar;
        this.d = s67Var;
        this.e = i;
    }
}
