package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ila implements Runnable {
    public final byte a = 0;
    public final toa b;
    public final rtb c;
    public final s87 d;
    public final int e;

    public ila(toa toaVar, rtb rtbVar, int i, s87 s87Var) {
        this.b = toaVar;
        this.c = rtbVar;
        this.e = i;
        this.d = s87Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                pd[] pdVarArr = {new pd(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = cda.B(i).v0(this.d, null, new ui0(pdVarArr, (byte) 10));
                if (v0 != 0) {
                    ol.e3(new lla(pdVarArr, i, v0, (byte) 0), 500L);
                    return;
                }
                return;
            default:
                toa toaVar = this.b;
                Context context = toaVar.getContext();
                rtb rtbVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
                pd pdVar = alertDialog$Builder.a;
                pdVar.Q0 = false;
                s87 s87Var = this.d;
                if (s87Var.b4()) {
                    pdVar.S = of6.M0(2131744467, null);
                    pdVar.U = of6.M0(2131744468, null);
                } else {
                    pdVar.S = of6.M0(2131744472, null);
                    pdVar.U = of6.M0(2131744473, null);
                }
                alertDialog$Builder.j(of6.M0(2131744484, null), new mn(toaVar, rtbVar, s87Var, this.e, (byte) 10));
                np8.y(null, 2131752562, alertDialog$Builder, null);
                return;
        }
    }

    public ila(toa toaVar, rtb rtbVar, s87 s87Var, int i) {
        this.b = toaVar;
        this.c = rtbVar;
        this.d = s87Var;
        this.e = i;
    }
}
