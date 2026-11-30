package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class sa2 implements Runnable {
    public final byte a;
    public final ta2 b;
    public final String c;

    public sa2(ta2 ta2Var, String str, byte b) {
        this.a = b;
        this.b = ta2Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ta2 ta2Var = this.b;
                String str = this.c;
                ta2Var.getClass();
                gl.d3(new sa2(ta2Var, str, (byte) 1));
                return;
            default:
                ta2 ta2Var2 = this.b;
                String str2 = this.c;
                ta2Var2.f = null;
                Utilities.g.c(new qn1(ta2Var2, str2, new ArrayList(ta2Var2.h.w), (byte) 18));
                return;
        }
    }
}
