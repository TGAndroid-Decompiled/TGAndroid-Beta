package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class lx7 implements Runnable {
    public final byte a;
    public final mx7 b;
    public final String c;

    public lx7(mx7 mx7Var, String str, byte b) {
        this.a = b;
        this.b = mx7Var;
        this.c = str;
    }

    @Override
    public final void run() {
        boolean z = true;
        switch (this.a) {
            case 0:
                mx7 mx7Var = this.b;
                String str = this.c;
                mx7Var.getClass();
                bm.f3(new lx7(mx7Var, str, (byte) 1));
                return;
            default:
                mx7 mx7Var2 = this.b;
                String str2 = this.c;
                p3a p3aVar = mx7Var2.h;
                int i = mx7Var2.n.s;
                p3aVar.g(str2, true, (i == 1 || i == 3) ? false : false, true, false, 0L, false, 0, 0);
                Utilities.g.b(new sj7(mx7Var2, str2, new ArrayList(mx7Var2.n.x), (byte) 17));
                return;
        }
    }
}
