package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class ve9 implements Runnable {
    public final byte a;
    public final e b;
    public final Context c;
    public final trb d;
    public final fp9 e;

    public ve9(e eVar, Context context, trb trbVar, fp9 fp9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = trbVar;
        this.e = fp9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fp9 fp9Var = this.e;
        trb trbVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                e31.b0(eVar).c(hl.O2(xd6.M0(2131754480, null), -1, 2, new zf1(context, (byte) 11), trbVar)).j();
                hl.d3(fp9Var);
                return;
            case 1:
                e31.b0(eVar).c(hl.O2(xd6.M0(2131754480, null), -1, 2, new zf1(context, (byte) 9), trbVar)).j();
                hl.d3(fp9Var);
                return;
            default:
                e31.b0(eVar).c(hl.O2(xd6.M0(2131754480, null), -1, 2, new zf1(context, (byte) 14), trbVar)).j();
                hl.d3(fp9Var);
                return;
        }
    }
}
