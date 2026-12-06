package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class i30 implements Runnable {
    public final byte a;
    public final k30 b;
    public final String c;

    public i30(k30 k30Var, String str, byte b) {
        this.a = b;
        this.b = k30Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                k30 k30Var = this.b;
                String str = this.c;
                k30Var.f = null;
                ul.e3(new i30(k30Var, str, (byte) 1));
                return;
            default:
                k30 k30Var2 = this.b;
                String str2 = this.c;
                k30Var2.getClass();
                Utilities.g.b(new j30(k30Var2, str2, new ArrayList(k30Var2.n.m2)));
                return;
        }
    }
}
