package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class nd9 implements Runnable {
    public final byte a;
    public final e b;
    public final Context c;
    public final kqb d;
    public final ep9 e;

    public nd9(e eVar, Context context, kqb kqbVar, ep9 ep9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = kqbVar;
        this.e = ep9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ep9 ep9Var = this.e;
        kqb kqbVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                e31.b0(eVar).c(gl.O2(sc6.M0(2131754480, null), -1, 2, new zf1(context, (byte) 11), kqbVar)).j();
                gl.d3(ep9Var);
                return;
            case 1:
                e31.b0(eVar).c(gl.O2(sc6.M0(2131754480, null), -1, 2, new zf1(context, (byte) 9), kqbVar)).j();
                gl.d3(ep9Var);
                return;
            default:
                e31.b0(eVar).c(gl.O2(sc6.M0(2131754480, null), -1, 2, new zf1(context, (byte) 14), kqbVar)).j();
                gl.d3(ep9Var);
                return;
        }
    }
}
