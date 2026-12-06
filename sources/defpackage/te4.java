package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class te4 implements Runnable {
    public final byte a;
    public final df4 b;
    public final String c;

    public te4(df4 df4Var, String str, byte b) {
        this.a = b;
        this.b = df4Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                df4 df4Var = this.b;
                ne4 ne4Var = (ne4) df4Var.w.remove(this.c);
                if (ne4Var != null && ((ArrayList) ne4Var.e1.d).remove(ne4Var)) {
                    Utilities.d.b(new de4(ne4Var, (byte) 7));
                    return;
                }
                return;
            default:
                df4 df4Var2 = this.b;
                ne4 ne4Var2 = (ne4) df4Var2.w.remove(this.c);
                if (ne4Var2 != null && ((ArrayList) ne4Var2.e1.d).remove(ne4Var2)) {
                    Utilities.d.b(new de4(ne4Var2, (byte) 7));
                    return;
                }
                return;
        }
    }
}
