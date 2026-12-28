package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class nj9 implements Runnable {
    public final byte a;
    public final e b;
    public final Context c;
    public final wie d;
    public final or9 e;

    public nj9(e eVar, Context context, wie wieVar, or9 or9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = wieVar;
        this.e = or9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        or9 or9Var = this.e;
        wie wieVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                u41.b0(eVar).c(nm.S2(ki6.M0(2131754480, null), -1, 2, new qh1(context, (byte) 11), wieVar)).j();
                nm.h3(or9Var);
                return;
            case 1:
                u41.b0(eVar).c(nm.S2(ki6.M0(2131754480, null), -1, 2, new qh1(context, (byte) 9), wieVar)).j();
                nm.h3(or9Var);
                return;
            default:
                u41.b0(eVar).c(nm.S2(ki6.M0(2131754480, null), -1, 2, new qh1(context, (byte) 14), wieVar)).j();
                nm.h3(or9Var);
                return;
        }
    }
}
