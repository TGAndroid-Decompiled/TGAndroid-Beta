package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class c48 implements Runnable {
    public final byte a;
    public final d48 b;
    public final String c;

    public c48(d48 d48Var, String str, byte b) {
        this.a = b;
        this.b = d48Var;
        this.c = str;
    }

    @Override
    public final void run() {
        boolean z = true;
        switch (this.a) {
            case 0:
                d48 d48Var = this.b;
                String str = this.c;
                d48Var.getClass();
                cm.f3(new c48(d48Var, str, (byte) 1));
                return;
            default:
                d48 d48Var2 = this.b;
                String str2 = this.c;
                ica icaVar = d48Var2.h;
                int i = d48Var2.n.s;
                icaVar.g(str2, true, (i == 1 || i == 3) ? false : false, true, false, 0L, false, 0, 0);
                Utilities.g.b(new ln7((Object) d48Var2, str2, (Object) new ArrayList(d48Var2.n.x), (byte) 20));
                return;
        }
    }
}
