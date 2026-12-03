package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class ou7 implements Runnable {
    public final byte a;
    public final pu7 b;
    public final String c;

    public ou7(pu7 pu7Var, String str, byte b) {
        this.a = b;
        this.b = pu7Var;
        this.c = str;
    }

    @Override
    public final void run() {
        boolean z = true;
        switch (this.a) {
            case 0:
                pu7 pu7Var = this.b;
                String str = this.c;
                pu7Var.getClass();
                ol.d3(new ou7(pu7Var, str, (byte) 1));
                return;
            default:
                pu7 pu7Var2 = this.b;
                String str2 = this.c;
                b1a b1aVar = pu7Var2.h;
                int i = pu7Var2.n.s;
                b1aVar.g(str2, true, (i == 1 || i == 3) ? false : false, true, false, 0L, false, 0, 0);
                Utilities.g.c(new th7(pu7Var2, str2, new ArrayList(pu7Var2.n.x), (byte) 17));
                return;
        }
    }
}
