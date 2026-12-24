package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class dm9 implements Runnable {
    public final byte a;
    public final e b;
    public final Context c;
    public final k0c d;
    public final ay9 e;

    public dm9(e eVar, Context context, k0c k0cVar, ay9 ay9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = k0cVar;
        this.e = ay9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ay9 ay9Var = this.e;
        k0c k0cVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                j41.b0(eVar).c(bm.R2(wi6.M0(2131754480, null), -1, 2, new gh1(context, (byte) 11), k0cVar)).j();
                bm.g3(ay9Var);
                return;
            case 1:
                j41.b0(eVar).c(bm.R2(wi6.M0(2131754480, null), -1, 2, new gh1(context, (byte) 9), k0cVar)).j();
                bm.g3(ay9Var);
                return;
            default:
                j41.b0(eVar).c(bm.R2(wi6.M0(2131754480, null), -1, 2, new gh1(context, (byte) 14), k0cVar)).j();
                bm.g3(ay9Var);
                return;
        }
    }
}
