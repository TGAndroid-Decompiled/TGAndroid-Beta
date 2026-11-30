package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class jc4 implements Runnable {
    public final byte a;
    public final tc4 b;
    public final String c;

    public jc4(tc4 tc4Var, String str, byte b) {
        this.a = b;
        this.b = tc4Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                tc4 tc4Var = this.b;
                dc4 dc4Var = (dc4) tc4Var.w.remove(this.c);
                if (dc4Var != null && ((ArrayList) dc4Var.e1.d).remove(dc4Var)) {
                    Utilities.d.c(new tb4(dc4Var, (byte) 7));
                    return;
                }
                return;
            default:
                tc4 tc4Var2 = this.b;
                dc4 dc4Var2 = (dc4) tc4Var2.w.remove(this.c);
                if (dc4Var2 != null && ((ArrayList) dc4Var2.e1.d).remove(dc4Var2)) {
                    Utilities.d.c(new tb4(dc4Var2, (byte) 7));
                    return;
                }
                return;
        }
    }
}
