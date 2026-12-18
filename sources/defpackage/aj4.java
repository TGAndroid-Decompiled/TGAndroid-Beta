package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class aj4 implements Runnable {
    public final byte a;
    public final kj4 b;
    public final String c;

    public aj4(kj4 kj4Var, String str, byte b) {
        this.a = b;
        this.b = kj4Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                kj4 kj4Var = this.b;
                ui4 ui4Var = (ui4) kj4Var.w.remove(this.c);
                if (ui4Var != null && ((ArrayList) ui4Var.e1.d).remove(ui4Var)) {
                    Utilities.d.b(new ki4(ui4Var, (byte) 7));
                    return;
                }
                return;
            default:
                kj4 kj4Var2 = this.b;
                ui4 ui4Var2 = (ui4) kj4Var2.w.remove(this.c);
                if (ui4Var2 != null && ((ArrayList) ui4Var2.e1.d).remove(ui4Var2)) {
                    Utilities.d.b(new ki4(ui4Var2, (byte) 7));
                    return;
                }
                return;
        }
    }
}
