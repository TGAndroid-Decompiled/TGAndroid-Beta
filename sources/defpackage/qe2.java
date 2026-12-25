package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class qe2 implements Runnable {
    public final byte a;
    public final re2 b;
    public final String c;

    public qe2(re2 re2Var, String str, byte b) {
        this.a = b;
        this.b = re2Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                re2 re2Var = this.b;
                String str = this.c;
                re2Var.getClass();
                cn.g3(new qe2(re2Var, str, (byte) 1));
                return;
            default:
                re2 re2Var2 = this.b;
                String str2 = this.c;
                re2Var2.f = null;
                Utilities.g.b(new hr1(re2Var2, str2, new ArrayList(re2Var2.h.w), (byte) 15));
                return;
        }
    }
}
