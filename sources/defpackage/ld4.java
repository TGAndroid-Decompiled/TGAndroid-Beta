package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class ld4 implements Runnable {
    public final byte a;
    public final vd4 b;
    public final String c;

    public ld4(vd4 vd4Var, String str, byte b) {
        this.a = b;
        this.b = vd4Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                vd4 vd4Var = this.b;
                fd4 fd4Var = (fd4) vd4Var.w.remove(this.c);
                if (fd4Var != null && ((ArrayList) fd4Var.e1.d).remove(fd4Var)) {
                    Utilities.d.c(new vc4(fd4Var, (byte) 7));
                    return;
                }
                return;
            default:
                vd4 vd4Var2 = this.b;
                fd4 fd4Var2 = (fd4) vd4Var2.w.remove(this.c);
                if (fd4Var2 != null && ((ArrayList) fd4Var2.e1.d).remove(fd4Var2)) {
                    Utilities.d.c(new vc4(fd4Var2, (byte) 7));
                    return;
                }
                return;
        }
    }
}
