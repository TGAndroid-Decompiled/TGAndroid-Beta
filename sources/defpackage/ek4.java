package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class ek4 implements Runnable {
    public final byte a;
    public final ok4 b;
    public final String c;

    public ek4(ok4 ok4Var, String str, byte b) {
        this.a = b;
        this.b = ok4Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ok4 ok4Var = this.b;
                yj4 yj4Var = (yj4) ok4Var.w.remove(this.c);
                if (yj4Var != null && ((ArrayList) yj4Var.f1.d).remove(yj4Var)) {
                    Utilities.d.b(new oj4(yj4Var, (byte) 7));
                    return;
                }
                return;
            default:
                ok4 ok4Var2 = this.b;
                yj4 yj4Var2 = (yj4) ok4Var2.w.remove(this.c);
                if (yj4Var2 != null && ((ArrayList) yj4Var2.f1.d).remove(yj4Var2)) {
                    Utilities.d.b(new oj4(yj4Var2, (byte) 7));
                    return;
                }
                return;
        }
    }
}
