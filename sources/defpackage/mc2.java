package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class mc2 implements Runnable {
    public final byte a;
    public final nc2 b;
    public final String c;

    public mc2(nc2 nc2Var, String str, byte b) {
        this.a = b;
        this.b = nc2Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                nc2 nc2Var = this.b;
                String str = this.c;
                nc2Var.getClass();
                bm.g3(new mc2(nc2Var, str, (byte) 1));
                return;
            default:
                nc2 nc2Var2 = this.b;
                String str2 = this.c;
                nc2Var2.f = null;
                Utilities.g.b(new op1(nc2Var2, str2, new ArrayList(nc2Var2.h.w), (byte) 15));
                return;
        }
    }
}
