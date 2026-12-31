package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class uf9 implements Runnable {
    public final byte a;
    public final e b;
    public final Context c;
    public final wue d;
    public final cj9 e;

    public uf9(e eVar, Context context, wue wueVar, cj9 cj9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = wueVar;
        this.e = cj9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cj9 cj9Var = this.e;
        wue wueVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                j41.b0(eVar).c(pm.S2(rf6.M0(2131754480, null), -1, 2, new ch1(context, (byte) 11), wueVar)).j();
                pm.h3(cj9Var);
                return;
            case 1:
                j41.b0(eVar).c(pm.S2(rf6.M0(2131754480, null), -1, 2, new ch1(context, (byte) 9), wueVar)).j();
                pm.h3(cj9Var);
                return;
            default:
                j41.b0(eVar).c(pm.S2(rf6.M0(2131754480, null), -1, 2, new ch1(context, (byte) 14), wueVar)).j();
                pm.h3(cj9Var);
                return;
        }
    }
}
