package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class b40 implements Runnable {
    public final byte a;
    public final d40 b;
    public final String c;

    public b40(d40 d40Var, String str, byte b) {
        this.a = b;
        this.b = d40Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                d40 d40Var = this.b;
                String str = this.c;
                d40Var.f = null;
                pm.h3(new b40(d40Var, str, (byte) 1));
                return;
            default:
                d40 d40Var2 = this.b;
                String str2 = this.c;
                d40Var2.getClass();
                Utilities.g.b(new c40(d40Var2, str2, new ArrayList(d40Var2.n.p2)));
                return;
        }
    }
}
