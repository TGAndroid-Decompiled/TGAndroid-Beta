package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class n30 implements Runnable {
    public final byte a;
    public final p30 b;
    public final String c;

    public n30(p30 p30Var, String str, byte b) {
        this.a = b;
        this.b = p30Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                p30 p30Var = this.b;
                String str = this.c;
                p30Var.f = null;
                bm.f3(new n30(p30Var, str, (byte) 1));
                return;
            default:
                p30 p30Var2 = this.b;
                String str2 = this.c;
                p30Var2.getClass();
                Utilities.g.b(new o30(p30Var2, str2, new ArrayList(p30Var2.n.m2)));
                return;
        }
    }
}
