package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class bc2 implements Runnable {
    public final byte a;
    public final cc2 b;
    public final String c;

    public bc2(cc2 cc2Var, String str, byte b) {
        this.a = b;
        this.b = cc2Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                cc2 cc2Var = this.b;
                String str = this.c;
                cc2Var.getClass();
                pl.e3(new bc2(cc2Var, str, (byte) 1));
                return;
            default:
                cc2 cc2Var2 = this.b;
                String str2 = this.c;
                cc2Var2.f = null;
                Utilities.g.b(new ko1((Object) cc2Var2, str2, (Object) new ArrayList(cc2Var2.h.w), (byte) 17));
                return;
        }
    }
}
