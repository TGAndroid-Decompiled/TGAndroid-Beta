package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class gg4 implements Runnable {
    public final byte a;
    public final pg4 b;
    public final String c;

    public gg4(pg4 pg4Var, String str, byte b) {
        this.a = b;
        this.b = pg4Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                pg4 pg4Var = this.b;
                ag4 ag4Var = (ag4) pg4Var.w.remove(this.c);
                if (ag4Var != null && ((ArrayList) ag4Var.b1.d).remove(ag4Var)) {
                    Utilities.d.b(new qf4(ag4Var, (byte) 7));
                    return;
                }
                return;
            default:
                pg4 pg4Var2 = this.b;
                ag4 ag4Var2 = (ag4) pg4Var2.w.remove(this.c);
                if (ag4Var2 != null && ((ArrayList) ag4Var2.b1.d).remove(ag4Var2)) {
                    Utilities.d.b(new qf4(ag4Var2, (byte) 7));
                    return;
                }
                return;
        }
    }
}
