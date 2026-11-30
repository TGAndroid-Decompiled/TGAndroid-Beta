package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class mr7 implements Runnable {
    public final byte a;
    public final nr7 b;
    public final String c;

    public mr7(nr7 nr7Var, String str, byte b) {
        this.a = b;
        this.b = nr7Var;
        this.c = str;
    }

    @Override
    public final void run() {
        boolean z = true;
        switch (this.a) {
            case 0:
                nr7 nr7Var = this.b;
                String str = this.c;
                nr7Var.getClass();
                gl.d3(new mr7(nr7Var, str, (byte) 1));
                return;
            default:
                nr7 nr7Var2 = this.b;
                String str2 = this.c;
                cy9 cy9Var = nr7Var2.h;
                int i = nr7Var2.n.s;
                cy9Var.g(str2, true, (i == 1 || i == 3) ? false : false, true, false, 0L, false, 0, 0);
                Utilities.g.c(new oe7((Object) nr7Var2, (Object) str2, new ArrayList(nr7Var2.n.x), (byte) 17));
                return;
        }
    }
}
