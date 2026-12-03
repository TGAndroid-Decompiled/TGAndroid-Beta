package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class d30 implements Runnable {
    public final byte a;
    public final f30 b;
    public final String c;

    public d30(f30 f30Var, String str, byte b) {
        this.a = b;
        this.b = f30Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                f30 f30Var = this.b;
                String str = this.c;
                f30Var.f = null;
                pl.e3(new d30(f30Var, str, (byte) 1));
                return;
            default:
                f30 f30Var2 = this.b;
                String str2 = this.c;
                f30Var2.getClass();
                Utilities.g.b(new e30(f30Var2, str2, new ArrayList(f30Var2.n.m2)));
                return;
        }
    }
}
