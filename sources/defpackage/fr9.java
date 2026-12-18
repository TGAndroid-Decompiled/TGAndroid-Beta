package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class fr9 implements Runnable {
    public final byte a;
    public final e b;
    public final Context c;
    public final f6c d;
    public final ay9 e;

    public fr9(e eVar, Context context, f6c f6cVar, ay9 ay9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = f6cVar;
        this.e = ay9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ay9 ay9Var = this.e;
        f6c f6cVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                d51.b0(eVar).c(cm.Q2(on6.M0(2131754480, null), -1, 2, new di1(context, (byte) 11), f6cVar)).j();
                cm.f3(ay9Var);
                return;
            case 1:
                d51.b0(eVar).c(cm.Q2(on6.M0(2131754480, null), -1, 2, new di1(context, (byte) 9), f6cVar)).j();
                cm.f3(ay9Var);
                return;
            default:
                d51.b0(eVar).c(cm.Q2(on6.M0(2131754480, null), -1, 2, new di1(context, (byte) 14), f6cVar)).j();
                cm.f3(ay9Var);
                return;
        }
    }
}
