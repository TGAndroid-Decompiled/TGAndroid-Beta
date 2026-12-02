package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class ge4 implements Runnable {
    public final byte a;
    public final qe4 b;
    public final String c;

    public ge4(qe4 qe4Var, String str, byte b) {
        this.a = b;
        this.b = qe4Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                qe4 qe4Var = this.b;
                ae4 ae4Var = (ae4) qe4Var.w.remove(this.c);
                if (ae4Var != null && ((ArrayList) ae4Var.e1.d).remove(ae4Var)) {
                    Utilities.d.c(new qd4(ae4Var, (byte) 7));
                    return;
                }
                return;
            default:
                qe4 qe4Var2 = this.b;
                ae4 ae4Var2 = (ae4) qe4Var2.w.remove(this.c);
                if (ae4Var2 != null && ((ArrayList) ae4Var2.e1.d).remove(ae4Var2)) {
                    Utilities.d.c(new qd4(ae4Var2, (byte) 7));
                    return;
                }
                return;
        }
    }
}
