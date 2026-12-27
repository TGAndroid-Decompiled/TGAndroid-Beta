package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class oya implements Runnable {
    public final byte a = 0;
    public final s1b b;
    public final krd c;
    public final vh7 d;
    public final int e;

    public oya(s1b s1bVar, krd krdVar, int i, vh7 vh7Var) {
        this.b = s1bVar;
        this.c = krdVar;
        this.e = i;
        this.d = vh7Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                df[] dfVarArr = {new df(3, this.c, this.b.getContext())};
                int i = this.e;
                int v0 = wpa.B(i).v0(this.d, null, new pk0(dfVarArr, (byte) 10));
                if (v0 != 0) {
                    an.i3(new sya(dfVarArr, i, v0, (byte) 0), 500L);
                    return;
                }
                return;
            default:
                s1b s1bVar = this.b;
                Context context = s1bVar.getContext();
                krd krdVar = this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
                df dfVar = alertDialog$Builder.a;
                dfVar.Q0 = false;
                vh7 vh7Var = this.d;
                if (vh7Var.n4()) {
                    dfVar.V = qo6.M0(2131744277, null);
                    dfVar.X = qo6.M0(2131744278, null);
                } else {
                    dfVar.V = qo6.M0(2131744282, null);
                    dfVar.X = qo6.M0(2131744283, null);
                }
                alertDialog$Builder.j(qo6.M0(2131744294, null), new ap(s1bVar, krdVar, vh7Var, this.e, (byte) 10));
                g19.z(null, 2131752532, alertDialog$Builder, null);
                return;
        }
    }

    public oya(s1b s1bVar, krd krdVar, vh7 vh7Var, int i) {
        this.b = s1bVar;
        this.c = krdVar;
        this.d = vh7Var;
        this.e = i;
    }
}
