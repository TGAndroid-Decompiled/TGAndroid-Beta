package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class pu7 implements Runnable {
    public final byte a;
    public final qu7 b;
    public final String c;

    public pu7(qu7 qu7Var, String str, byte b) {
        this.a = b;
        this.b = qu7Var;
        this.c = str;
    }

    @Override
    public final void run() {
        boolean z = true;
        switch (this.a) {
            case 0:
                qu7 qu7Var = this.b;
                String str = this.c;
                qu7Var.getClass();
                pl.e3(new pu7(qu7Var, str, (byte) 1));
                return;
            default:
                qu7 qu7Var2 = this.b;
                String str2 = this.c;
                c1a c1aVar = qu7Var2.h;
                int i = qu7Var2.n.s;
                c1aVar.g(str2, true, (i == 1 || i == 3) ? false : false, true, false, 0L, false, 0, 0);
                Utilities.g.b(new vh7(qu7Var2, str2, new ArrayList(qu7Var2.n.x), (byte) 17));
                return;
        }
    }
}
