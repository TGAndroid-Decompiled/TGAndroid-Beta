package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class cc2 implements Runnable {
    public final byte a;
    public final t42 b;
    public final String c;

    public cc2(t42 t42Var, String str, byte b) {
        this.a = b;
        this.b = t42Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                t42 t42Var = this.b;
                String str = this.c;
                t42Var.getClass();
                nm.h3(new cc2(t42Var, str, (byte) 1));
                return;
            default:
                t42 t42Var2 = this.b;
                String str2 = this.c;
                t42Var2.h = null;
                Utilities.g.b(new up1(t42Var2, str2, new ArrayList(((dc2) t42Var2.n).w), (byte) 15));
                return;
        }
    }
}
