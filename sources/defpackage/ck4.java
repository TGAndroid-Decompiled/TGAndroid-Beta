package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class ck4 implements Runnable {
    public final byte a;
    public final mk4 b;
    public final String c;

    public ck4(mk4 mk4Var, String str, byte b) {
        this.a = b;
        this.b = mk4Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                mk4 mk4Var = this.b;
                wj4 wj4Var = (wj4) mk4Var.w.remove(this.c);
                if (wj4Var != null && ((ArrayList) wj4Var.f1.d).remove(wj4Var)) {
                    Utilities.d.b(new mj4(wj4Var, (byte) 7));
                    return;
                }
                return;
            default:
                mk4 mk4Var2 = this.b;
                wj4 wj4Var2 = (wj4) mk4Var2.w.remove(this.c);
                if (wj4Var2 != null && ((ArrayList) wj4Var2.f1.d).remove(wj4Var2)) {
                    Utilities.d.b(new mj4(wj4Var2, (byte) 7));
                    return;
                }
                return;
        }
    }
}
