package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class kla implements Runnable {
    public final byte a = 0;
    public final uoa b;
    public final stb c;
    public final u87 d;
    public final int e;

    public kla(uoa uoaVar, stb stbVar, int i, u87 u87Var) {
        this.b = uoaVar;
        this.c = stbVar;
        this.e = i;
        this.d = u87Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                qd[] qdVarArr = {new qd(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = dda.B(i).v0(this.d, null, new vi0(qdVarArr, (byte) 10));
                if (v0 != 0) {
                    pl.f3(new ola(qdVarArr, i, v0, (byte) 0), 500L);
                    return;
                }
                return;
            default:
                uoa uoaVar = this.b;
                Context context = uoaVar.getContext();
                stb stbVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
                qd qdVar = alertDialog$Builder.a;
                qdVar.Q0 = false;
                u87 u87Var = this.d;
                if (u87Var.c4()) {
                    qdVar.S = qf6.M0(2131744465, null);
                    qdVar.U = qf6.M0(2131744466, null);
                } else {
                    qdVar.S = qf6.M0(2131744470, null);
                    qdVar.U = qf6.M0(2131744471, null);
                }
                alertDialog$Builder.j(qf6.M0(2131744482, null), new nn(uoaVar, stbVar, u87Var, this.e, (byte) 10));
                op8.y(null, 2131752562, alertDialog$Builder, null);
                return;
        }
    }

    public kla(uoa uoaVar, stb stbVar, u87 u87Var, int i) {
        this.b = uoaVar;
        this.c = stbVar;
        this.d = u87Var;
        this.e = i;
    }
}
