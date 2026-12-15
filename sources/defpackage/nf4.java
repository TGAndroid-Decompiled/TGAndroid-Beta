package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class nf4 implements Runnable {
    public final byte a;
    public final xf4 b;
    public final String c;

    public nf4(xf4 xf4Var, String str, byte b) {
        this.a = b;
        this.b = xf4Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                xf4 xf4Var = this.b;
                hf4 hf4Var = (hf4) xf4Var.w.remove(this.c);
                if (hf4Var != null && ((ArrayList) hf4Var.e1.d).remove(hf4Var)) {
                    Utilities.d.b(new xe4(hf4Var, (byte) 7));
                    return;
                }
                return;
            default:
                xf4 xf4Var2 = this.b;
                hf4 hf4Var2 = (hf4) xf4Var2.w.remove(this.c);
                if (hf4Var2 != null && ((ArrayList) hf4Var2.e1.d).remove(hf4Var2)) {
                    Utilities.d.b(new xe4(hf4Var2, (byte) 7));
                    return;
                }
                return;
        }
    }
}
