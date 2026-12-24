package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class d42 implements Runnable {
    public final byte a;
    public final e42 b;
    public final String c;
    public final int d;

    public d42(e42 e42Var, String str, int i, byte b) {
        this.a = b;
        this.b = e42Var;
        this.c = str;
        this.d = i;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                e42 e42Var = this.b;
                String str = this.c;
                int i = this.d;
                e42Var.getClass();
                bm.g3(new d42(e42Var, str, i, (byte) 1));
                return;
            default:
                e42 e42Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                e42Var2.getClass();
                int i3 = znc.t0;
                Utilities.g.b(new o01(e42Var2, str2, new ArrayList(yx2.r(i3).Z.values()), new ArrayList(yx2.r(i3).f0), i3, i2));
                return;
        }
    }
}
