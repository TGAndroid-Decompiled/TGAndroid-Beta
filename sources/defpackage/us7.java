package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class us7 implements Runnable {
    public final byte a;
    public final vs7 b;
    public final String c;

    public us7(vs7 vs7Var, String str, byte b) {
        this.a = b;
        this.b = vs7Var;
        this.c = str;
    }

    @Override
    public final void run() {
        boolean z = true;
        switch (this.a) {
            case 0:
                vs7 vs7Var = this.b;
                String str = this.c;
                vs7Var.getClass();
                hl.d3(new us7(vs7Var, str, (byte) 1));
                return;
            default:
                vs7 vs7Var2 = this.b;
                String str2 = this.c;
                jz9 jz9Var = vs7Var2.h;
                int i = vs7Var2.n.s;
                jz9Var.g(str2, true, (i == 1 || i == 3) ? false : false, true, false, 0L, false, 0, 0);
                Utilities.g.c(new qf7((Object) vs7Var2, (Object) str2, new ArrayList(vs7Var2.n.x), (byte) 17));
                return;
        }
    }
}
