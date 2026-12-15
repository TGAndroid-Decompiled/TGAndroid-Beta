package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class nc2 implements Runnable {
    public final byte a;
    public final oc2 b;
    public final String c;

    public nc2(oc2 oc2Var, String str, byte b) {
        this.a = b;
        this.b = oc2Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                oc2 oc2Var = this.b;
                String str = this.c;
                oc2Var.getClass();
                bm.f3(new nc2(oc2Var, str, (byte) 1));
                return;
            default:
                oc2 oc2Var2 = this.b;
                String str2 = this.c;
                oc2Var2.f = null;
                Utilities.g.b(new ip1(oc2Var2, str2, new ArrayList(oc2Var2.h.w), (byte) 14));
                return;
        }
    }
}
