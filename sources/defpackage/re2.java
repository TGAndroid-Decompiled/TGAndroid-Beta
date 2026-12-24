package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class re2 implements Runnable {
    public final byte a;
    public final se2 b;
    public final String c;

    public re2(se2 se2Var, String str, byte b) {
        this.a = b;
        this.b = se2Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                se2 se2Var = this.b;
                String str = this.c;
                se2Var.getClass();
                cn.g3(new re2(se2Var, str, (byte) 1));
                return;
            default:
                se2 se2Var2 = this.b;
                String str2 = this.c;
                se2Var2.f = null;
                Utilities.g.b(new jr1(se2Var2, str2, new ArrayList(se2Var2.h.w), (byte) 15));
                return;
        }
    }
}
