package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class fg4 implements Runnable {
    public final byte a;
    public final og4 b;
    public final String c;

    public fg4(og4 og4Var, String str, byte b) {
        this.a = b;
        this.b = og4Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                og4 og4Var = this.b;
                zf4 zf4Var = (zf4) og4Var.w.remove(this.c);
                if (zf4Var != null && ((ArrayList) zf4Var.b1.d).remove(zf4Var)) {
                    Utilities.d.b(new pf4(zf4Var, (byte) 7));
                    return;
                }
                return;
            default:
                og4 og4Var2 = this.b;
                zf4 zf4Var2 = (zf4) og4Var2.w.remove(this.c);
                if (zf4Var2 != null && ((ArrayList) zf4Var2.b1.d).remove(zf4Var2)) {
                    Utilities.d.b(new pf4(zf4Var2, (byte) 7));
                    return;
                }
                return;
        }
    }
}
