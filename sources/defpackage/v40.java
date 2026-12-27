package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class v40 implements Runnable {
    public final byte a;
    public final x40 b;
    public final String c;

    public v40(x40 x40Var, String str, byte b) {
        this.a = b;
        this.b = x40Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                x40 x40Var = this.b;
                String str = this.c;
                x40Var.f = null;
                an.h3(new v40(x40Var, str, (byte) 1));
                return;
            default:
                x40 x40Var2 = this.b;
                String str2 = this.c;
                x40Var2.getClass();
                Utilities.g.b(new w40(x40Var2, str2, new ArrayList(x40Var2.n.p2)));
                return;
        }
    }
}
