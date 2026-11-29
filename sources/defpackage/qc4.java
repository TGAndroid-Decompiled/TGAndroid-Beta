package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class qc4 implements Runnable {
    public final byte a;
    public final ad4 b;
    public final String c;

    public qc4(ad4 ad4Var, String str, byte b) {
        this.a = b;
        this.b = ad4Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ad4 ad4Var = this.b;
                kc4 kc4Var = (kc4) ad4Var.w.remove(this.c);
                if (kc4Var != null && ((ArrayList) kc4Var.e1.d).remove(kc4Var)) {
                    Utilities.d.c(new ac4(kc4Var, (byte) 7));
                    return;
                }
                return;
            default:
                ad4 ad4Var2 = this.b;
                kc4 kc4Var2 = (kc4) ad4Var2.w.remove(this.c);
                if (kc4Var2 != null && ((ArrayList) kc4Var2.e1.d).remove(kc4Var2)) {
                    Utilities.d.c(new ac4(kc4Var2, (byte) 7));
                    return;
                }
                return;
        }
    }
}
