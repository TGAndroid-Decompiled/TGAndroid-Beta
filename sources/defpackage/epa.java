package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class epa implements Runnable {
    public final byte a = 0;
    public final rsa b;
    public final ayb c;
    public final bb7 d;
    public final int e;

    public epa(rsa rsaVar, ayb aybVar, int i, bb7 bb7Var) {
        this.b = rsaVar;
        this.c = aybVar;
        this.e = i;
        this.d = bb7Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                de[] deVarArr = {new de(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = rga.B(i).v0(this.d, null, new gj0(deVarArr, (byte) 10));
                if (v0 != 0) {
                    bm.g3(new jpa(deVarArr, i, v0, (byte) 0), 500L);
                    return;
                }
                return;
            default:
                rsa rsaVar = this.b;
                Context context = rsaVar.getContext();
                ayb aybVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar, context);
                de deVar = alertDialog$Builder.a;
                deVar.N0 = false;
                bb7 bb7Var = this.d;
                if (bb7Var.d4()) {
                    deVar.S = ii6.M0(2131744384, null);
                    deVar.U = ii6.M0(2131744385, null);
                } else {
                    deVar.S = ii6.M0(2131744389, null);
                    deVar.U = ii6.M0(2131744390, null);
                }
                alertDialog$Builder.j(ii6.M0(2131744401, null), new ao(rsaVar, aybVar, bb7Var, this.e, (byte) 10));
                dt8.z(null, 2131752564, alertDialog$Builder, null);
                return;
        }
    }

    public epa(rsa rsaVar, ayb aybVar, bb7 bb7Var, int i) {
        this.b = rsaVar;
        this.c = aybVar;
        this.d = bb7Var;
        this.e = i;
    }
}
