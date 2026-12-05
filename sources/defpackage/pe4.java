package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class pe4 implements Runnable {
    public final byte a;
    public final ze4 b;
    public final String c;

    public pe4(ze4 ze4Var, String str, byte b) {
        this.a = b;
        this.b = ze4Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ze4 ze4Var = this.b;
                je4 je4Var = (je4) ze4Var.w.remove(this.c);
                if (je4Var != null && ((ArrayList) je4Var.e1.d).remove(je4Var)) {
                    Utilities.d.b(new zd4(je4Var, (byte) 7));
                    return;
                }
                return;
            default:
                ze4 ze4Var2 = this.b;
                je4 je4Var2 = (je4) ze4Var2.w.remove(this.c);
                if (je4Var2 != null && ((ArrayList) je4Var2.e1.d).remove(je4Var2)) {
                    Utilities.d.b(new zd4(je4Var2, (byte) 7));
                    return;
                }
                return;
        }
    }
}
