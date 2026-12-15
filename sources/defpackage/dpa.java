package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class dpa implements Runnable {
    public final byte a = 0;
    public final qsa b;
    public final yxb c;
    public final ab7 d;
    public final int e;

    public dpa(qsa qsaVar, yxb yxbVar, int i, ab7 ab7Var) {
        this.b = qsaVar;
        this.c = yxbVar;
        this.e = i;
        this.d = ab7Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                de[] deVarArr = {new de(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = qga.B(i).v0(this.d, null, new gj0(deVarArr, (byte) 10));
                if (v0 != 0) {
                    bm.g3(new ipa(deVarArr, i, v0, (byte) 0), 500L);
                    return;
                }
                return;
            default:
                qsa qsaVar = this.b;
                Context context = qsaVar.getContext();
                yxb yxbVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yxbVar, context);
                de deVar = alertDialog$Builder.a;
                deVar.N0 = false;
                ab7 ab7Var = this.d;
                if (ab7Var.d4()) {
                    deVar.S = hi6.M0(2131744384, null);
                    deVar.U = hi6.M0(2131744385, null);
                } else {
                    deVar.S = hi6.M0(2131744389, null);
                    deVar.U = hi6.M0(2131744390, null);
                }
                alertDialog$Builder.j(hi6.M0(2131744401, null), new ao(qsaVar, yxbVar, ab7Var, this.e, (byte) 10));
                ct8.z(null, 2131752564, alertDialog$Builder, null);
                return;
        }
    }

    public dpa(qsa qsaVar, yxb yxbVar, ab7 ab7Var, int i) {
        this.b = qsaVar;
        this.c = yxbVar;
        this.d = ab7Var;
        this.e = i;
    }
}
