package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class ta2 implements Runnable {
    public final byte a;
    public final ua2 b;
    public final String c;

    public ta2(ua2 ua2Var, String str, byte b) {
        this.a = b;
        this.b = ua2Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ua2 ua2Var = this.b;
                String str = this.c;
                ua2Var.getClass();
                hl.d3(new ta2(ua2Var, str, (byte) 1));
                return;
            default:
                ua2 ua2Var2 = this.b;
                String str2 = this.c;
                ua2Var2.f = null;
                Utilities.g.c(new qn1(ua2Var2, str2, new ArrayList(ua2Var2.h.w), (byte) 18));
                return;
        }
    }
}
