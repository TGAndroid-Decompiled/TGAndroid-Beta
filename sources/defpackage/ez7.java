package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class ez7 implements Runnable {
    public final byte a;
    public final fz7 b;
    public final String c;

    public ez7(fz7 fz7Var, String str, byte b) {
        this.a = b;
        this.b = fz7Var;
        this.c = str;
    }

    @Override
    public final void run() {
        boolean z = true;
        switch (this.a) {
            case 0:
                fz7 fz7Var = this.b;
                String str = this.c;
                fz7Var.getClass();
                bm.g3(new ez7(fz7Var, str, (byte) 1));
                return;
            default:
                fz7 fz7Var2 = this.b;
                String str2 = this.c;
                m6a m6aVar = fz7Var2.h;
                int i = fz7Var2.n.s;
                m6aVar.g(str2, true, (i == 1 || i == 3) ? false : false, true, false, 0L, false, 0, 0);
                Utilities.g.b(new ki7((Object) fz7Var2, (Object) str2, new ArrayList(fz7Var2.n.x), (byte) 23));
                return;
        }
    }
}
