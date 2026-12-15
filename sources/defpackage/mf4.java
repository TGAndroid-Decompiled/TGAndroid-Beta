package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class mf4 implements Runnable {
    public final byte a;
    public final wf4 b;
    public final String c;

    public mf4(wf4 wf4Var, String str, byte b) {
        this.a = b;
        this.b = wf4Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                wf4 wf4Var = this.b;
                gf4 gf4Var = (gf4) wf4Var.w.remove(this.c);
                if (gf4Var != null && ((ArrayList) gf4Var.e1.d).remove(gf4Var)) {
                    Utilities.d.b(new we4(gf4Var, (byte) 7));
                    return;
                }
                return;
            default:
                wf4 wf4Var2 = this.b;
                gf4 gf4Var2 = (gf4) wf4Var2.w.remove(this.c);
                if (gf4Var2 != null && ((ArrayList) gf4Var2.e1.d).remove(gf4Var2)) {
                    Utilities.d.b(new we4(gf4Var2, (byte) 7));
                    return;
                }
                return;
        }
    }
}
