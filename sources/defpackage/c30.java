package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class c30 implements Runnable {
    public final byte a;
    public final e30 b;
    public final String c;

    public c30(e30 e30Var, String str, byte b) {
        this.a = b;
        this.b = e30Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                e30 e30Var = this.b;
                String str = this.c;
                e30Var.f = null;
                ol.d3(new c30(e30Var, str, (byte) 1));
                return;
            default:
                e30 e30Var2 = this.b;
                String str2 = this.c;
                e30Var2.getClass();
                Utilities.g.c(new d30(e30Var2, str2, new ArrayList(e30Var2.n.m2)));
                return;
        }
    }
}
