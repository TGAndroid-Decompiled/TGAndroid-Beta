package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class kc2 implements Runnable {
    public final byte a;
    public final lc2 b;
    public final String c;

    public kc2(lc2 lc2Var, String str, byte b) {
        this.a = b;
        this.b = lc2Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                lc2 lc2Var = this.b;
                String str = this.c;
                lc2Var.getClass();
                bm.f3(new kc2(lc2Var, str, (byte) 1));
                return;
            default:
                lc2 lc2Var2 = this.b;
                String str2 = this.c;
                lc2Var2.f = null;
                Utilities.g.b(new yo1(lc2Var2, str2, new ArrayList(lc2Var2.h.w), (byte) 17));
                return;
        }
    }
}
