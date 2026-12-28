package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class foa implements Runnable {
    public final byte a = 0;
    public final uqa b;
    public final wie c;
    public final xa7 d;
    public final int e;

    public foa(uqa uqaVar, wie wieVar, int i, xa7 xa7Var) {
        this.b = uqaVar;
        this.c = wieVar;
        this.e = i;
        this.d = xa7Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ze[] zeVarArr = {new ze(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = vfa.B(i).v0(this.d, null, new wj0(zeVarArr, (byte) 10));
                if (v0 != 0) {
                    nm.i3(new joa(zeVarArr, i, v0, (byte) 0), 500L);
                    return;
                }
                return;
            default:
                uqa uqaVar = this.b;
                Context context = uqaVar.getContext();
                wie wieVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, context);
                ze zeVar = alertDialog$Builder.a;
                zeVar.Q0 = false;
                xa7 xa7Var = this.d;
                if (xa7Var.o4()) {
                    zeVar.V = ki6.M0(2131744277, null);
                    zeVar.X = ki6.M0(2131744278, null);
                } else {
                    zeVar.V = ki6.M0(2131744282, null);
                    zeVar.X = ki6.M0(2131744283, null);
                }
                alertDialog$Builder.j(ki6.M0(2131744294, null), new no(uqaVar, wieVar, xa7Var, this.e, (byte) 10));
                vs8.z(null, 2131752532, alertDialog$Builder, null);
                return;
        }
    }

    public foa(uqa uqaVar, wie wieVar, xa7 xa7Var, int i) {
        this.b = uqaVar;
        this.c = wieVar;
        this.d = xa7Var;
        this.e = i;
    }
}
