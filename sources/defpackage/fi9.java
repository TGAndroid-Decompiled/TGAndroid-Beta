package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class fi9 implements Runnable {
    public final byte a;
    public final e b;
    public final Context c;
    public final nvb d;
    public final si9 e;

    public fi9(e eVar, Context context, nvb nvbVar, si9 si9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = nvbVar;
        this.e = si9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        si9 si9Var = this.e;
        nvb nvbVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                h41.b0(eVar).c(ul.P2(fg6.M0(2131754480, null), -1, 2, new eh1(context, (byte) 11), nvbVar)).j();
                ul.e3(si9Var);
                return;
            case 1:
                h41.b0(eVar).c(ul.P2(fg6.M0(2131754480, null), -1, 2, new eh1(context, (byte) 9), nvbVar)).j();
                ul.e3(si9Var);
                return;
            default:
                h41.b0(eVar).c(ul.P2(fg6.M0(2131754480, null), -1, 2, new eh1(context, (byte) 14), nvbVar)).j();
                ul.e3(si9Var);
                return;
        }
    }
}
