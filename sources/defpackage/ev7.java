package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class ev7 implements Runnable {
    public final byte a;
    public final fv7 b;
    public final String c;

    public ev7(fv7 fv7Var, String str, byte b) {
        this.a = b;
        this.b = fv7Var;
        this.c = str;
    }

    @Override
    public final void run() {
        boolean z = true;
        switch (this.a) {
            case 0:
                fv7 fv7Var = this.b;
                String str = this.c;
                fv7Var.getClass();
                pm.h3(new ev7(fv7Var, str, (byte) 1));
                return;
            default:
                fv7 fv7Var2 = this.b;
                String str2 = this.c;
                sz9 sz9Var = fv7Var2.h;
                int i = fv7Var2.n.s;
                sz9Var.g(str2, true, (i == 1 || i == 3) ? false : false, true, false, 0L, false, 0, 0);
                Utilities.g.b(new xc7(fv7Var2, str2, new ArrayList(fv7Var2.n.x), (byte) 26));
                return;
        }
    }
}
