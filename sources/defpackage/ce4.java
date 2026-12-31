package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class ce4 implements Runnable {
    public final byte a;
    public final le4 b;
    public final String c;

    public ce4(le4 le4Var, String str, byte b) {
        this.a = b;
        this.b = le4Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                le4 le4Var = this.b;
                wd4 wd4Var = (wd4) le4Var.w.remove(this.c);
                if (wd4Var != null && ((ArrayList) wd4Var.b1.d).remove(wd4Var)) {
                    Utilities.d.b(new md4(wd4Var, (byte) 7));
                    return;
                }
                return;
            default:
                le4 le4Var2 = this.b;
                wd4 wd4Var2 = (wd4) le4Var2.w.remove(this.c);
                if (wd4Var2 != null && ((ArrayList) wd4Var2.b1.d).remove(wd4Var2)) {
                    Utilities.d.b(new md4(wd4Var2, (byte) 7));
                    return;
                }
                return;
        }
    }
}
