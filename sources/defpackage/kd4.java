package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class kd4 implements Runnable {
    public final byte a;
    public final ud4 b;
    public final String c;

    public kd4(ud4 ud4Var, String str, byte b) {
        this.a = b;
        this.b = ud4Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ud4 ud4Var = this.b;
                ed4 ed4Var = (ed4) ud4Var.w.remove(this.c);
                if (ed4Var != null && ((ArrayList) ed4Var.e1.d).remove(ed4Var)) {
                    Utilities.d.c(new uc4(ed4Var, (byte) 7));
                    return;
                }
                return;
            default:
                ud4 ud4Var2 = this.b;
                ed4 ed4Var2 = (ed4) ud4Var2.w.remove(this.c);
                if (ed4Var2 != null && ((ArrayList) ed4Var2.e1.d).remove(ed4Var2)) {
                    Utilities.d.c(new uc4(ed4Var2, (byte) 7));
                    return;
                }
                return;
        }
    }
}
