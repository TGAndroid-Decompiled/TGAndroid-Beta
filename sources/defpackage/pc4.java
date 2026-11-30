package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class pc4 implements Runnable {
    public final byte a;
    public final zc4 b;
    public final String c;

    public pc4(zc4 zc4Var, String str, byte b) {
        this.a = b;
        this.b = zc4Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                zc4 zc4Var = this.b;
                jc4 jc4Var = (jc4) zc4Var.w.remove(this.c);
                if (jc4Var != null && ((ArrayList) jc4Var.e1.d).remove(jc4Var)) {
                    Utilities.d.c(new zb4(jc4Var, (byte) 7));
                    return;
                }
                return;
            default:
                zc4 zc4Var2 = this.b;
                jc4 jc4Var2 = (jc4) zc4Var2.w.remove(this.c);
                if (jc4Var2 != null && ((ArrayList) jc4Var2.e1.d).remove(jc4Var2)) {
                    Utilities.d.c(new zb4(jc4Var2, (byte) 7));
                    return;
                }
                return;
        }
    }
}
