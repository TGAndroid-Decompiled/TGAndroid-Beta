package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class rma implements Runnable {
    public final byte a = 0;
    public final bqa b;
    public final hvb c;
    public final e97 d;
    public final int e;

    public rma(bqa bqaVar, hvb hvbVar, int i, e97 e97Var) {
        this.b = bqaVar;
        this.c = hvbVar;
        this.e = i;
        this.d = e97Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                qd[] qdVarArr = {new qd(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = kea.B(i).v0(this.d, null, new vi0(qdVarArr, (byte) 10));
                if (v0 != 0) {
                    pl.f3(new vma(qdVarArr, i, v0, (byte) 0), 500L);
                    return;
                }
                return;
            default:
                bqa bqaVar = this.b;
                Context context = bqaVar.getContext();
                hvb hvbVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar, context);
                qd qdVar = alertDialog$Builder.a;
                qdVar.Q0 = false;
                e97 e97Var = this.d;
                if (e97Var.c4()) {
                    qdVar.S = ag6.M0(2131744422, null);
                    qdVar.U = ag6.M0(2131744423, null);
                } else {
                    qdVar.S = ag6.M0(2131744427, null);
                    qdVar.U = ag6.M0(2131744428, null);
                }
                alertDialog$Builder.j(ag6.M0(2131744439, null), new nn(bqaVar, hvbVar, e97Var, this.e, (byte) 10));
                xq8.y(null, 2131752562, alertDialog$Builder, null);
                return;
        }
    }

    public rma(bqa bqaVar, hvb hvbVar, e97 e97Var, int i) {
        this.b = bqaVar;
        this.c = hvbVar;
        this.d = e97Var;
        this.e = i;
    }
}
