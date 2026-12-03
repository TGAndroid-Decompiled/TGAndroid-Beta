package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class fe4 implements Runnable {
    public final byte a;
    public final pe4 b;
    public final String c;

    public fe4(pe4 pe4Var, String str, byte b) {
        this.a = b;
        this.b = pe4Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                pe4 pe4Var = this.b;
                zd4 zd4Var = (zd4) pe4Var.w.remove(this.c);
                if (zd4Var != null && ((ArrayList) zd4Var.e1.d).remove(zd4Var)) {
                    Utilities.d.c(new pd4(zd4Var, (byte) 7));
                    return;
                }
                return;
            default:
                pe4 pe4Var2 = this.b;
                zd4 zd4Var2 = (zd4) pe4Var2.w.remove(this.c);
                if (zd4Var2 != null && ((ArrayList) zd4Var2.e1.d).remove(zd4Var2)) {
                    Utilities.d.c(new pd4(zd4Var2, (byte) 7));
                    return;
                }
                return;
        }
    }
}
