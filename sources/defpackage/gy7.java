package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class gy7 implements Runnable {
    public final byte a;
    public final hy7 b;
    public final String c;

    public gy7(hy7 hy7Var, String str, byte b) {
        this.a = b;
        this.b = hy7Var;
        this.c = str;
    }

    @Override
    public final void run() {
        boolean z = true;
        switch (this.a) {
            case 0:
                hy7 hy7Var = this.b;
                String str = this.c;
                hy7Var.getClass();
                nm.h3(new gy7(hy7Var, str, (byte) 1));
                return;
            default:
                hy7 hy7Var2 = this.b;
                String str2 = this.c;
                v3a v3aVar = hy7Var2.h;
                int i = hy7Var2.n.s;
                v3aVar.g(str2, true, (i == 1 || i == 3) ? false : false, true, false, 0L, false, 0, 0);
                Utilities.g.b(new jg7(hy7Var2, str2, new ArrayList(hy7Var2.n.x), (byte) 24));
                return;
        }
    }
}
