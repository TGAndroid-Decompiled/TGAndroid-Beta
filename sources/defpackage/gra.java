package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class gra implements Runnable {
    public final byte a = 0;
    public final kua b;
    public final k0c c;
    public final fc7 d;
    public final int e;

    public gra(kua kuaVar, k0c k0cVar, int i, fc7 fc7Var) {
        this.b = kuaVar;
        this.c = k0cVar;
        this.e = i;
        this.d = fc7Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                de[] deVarArr = {new de(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = pia.B(i).v0(this.d, null, new gj0(deVarArr, (byte) 10));
                if (v0 != 0) {
                    bm.h3(new kra(deVarArr, i, v0, (byte) 0), 500L);
                    return;
                }
                return;
            default:
                kua kuaVar = this.b;
                Context context = kuaVar.getContext();
                k0c k0cVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context);
                de deVar = alertDialog$Builder.a;
                deVar.N0 = false;
                fc7 fc7Var = this.d;
                if (fc7Var.l4()) {
                    deVar.S = wi6.M0(2131744305, null);
                    deVar.U = wi6.M0(2131744306, null);
                } else {
                    deVar.S = wi6.M0(2131744310, null);
                    deVar.U = wi6.M0(2131744311, null);
                }
                alertDialog$Builder.j(wi6.M0(2131744322, null), new ao(kuaVar, k0cVar, fc7Var, this.e, (byte) 10));
                vu8.z(null, 2131752564, alertDialog$Builder, null);
                return;
        }
    }

    public gra(kua kuaVar, k0c k0cVar, fc7 fc7Var, int i) {
        this.b = kuaVar;
        this.c = k0cVar;
        this.d = fc7Var;
        this.e = i;
    }
}
