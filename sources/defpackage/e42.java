package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class e42 implements Runnable {
    public final byte a;
    public final f42 b;
    public final String c;
    public final int d;

    public e42(f42 f42Var, String str, int i, byte b) {
        this.a = b;
        this.b = f42Var;
        this.c = str;
        this.d = i;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                f42 f42Var = this.b;
                String str = this.c;
                int i = this.d;
                f42Var.getClass();
                pl.e3(new e42(f42Var, str, i, (byte) 1));
                return;
            default:
                f42 f42Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                f42Var2.getClass();
                int i3 = nic.t0;
                Utilities.g.b(new h01(f42Var2, str2, new ArrayList(ix2.r(i3).Z.values()), new ArrayList(ix2.r(i3).f0), i3, i2));
                return;
        }
    }
}
