package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class fxa implements Runnable {
    public final byte a = 0;
    public final m0b b;
    public final f6c c;
    public final ug7 d;
    public final int e;

    public fxa(m0b m0bVar, f6c f6cVar, int i, ug7 ug7Var) {
        this.b = m0bVar;
        this.c = f6cVar;
        this.e = i;
        this.d = ug7Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ee[] eeVarArr = {new ee(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = noa.B(i).v0(this.d, null, new sj0(eeVarArr, (byte) 10));
                if (v0 != 0) {
                    cm.g3(new kxa(eeVarArr, i, v0, (byte) 0), 500L);
                    return;
                }
                return;
            default:
                m0b m0bVar = this.b;
                Context context = m0bVar.getContext();
                f6c f6cVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
                ee eeVar = alertDialog$Builder.a;
                eeVar.Q0 = false;
                ug7 ug7Var = this.d;
                if (ug7Var.g4()) {
                    eeVar.V = on6.M0(2131744348, null);
                    eeVar.X = on6.M0(2131744349, null);
                } else {
                    eeVar.V = on6.M0(2131744353, null);
                    eeVar.X = on6.M0(2131744354, null);
                }
                alertDialog$Builder.j(on6.M0(2131744365, null), new bo(m0bVar, f6cVar, ug7Var, this.e, (byte) 10));
                wz8.z(null, 2131752564, alertDialog$Builder, null);
                return;
        }
    }

    public fxa(m0b m0bVar, f6c f6cVar, ug7 ug7Var, int i) {
        this.b = m0bVar;
        this.c = f6cVar;
        this.d = ug7Var;
        this.e = i;
    }
}
