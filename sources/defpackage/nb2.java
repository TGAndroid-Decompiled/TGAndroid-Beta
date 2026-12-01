package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class nb2 implements Runnable {
    public final byte a;
    public final ob2 b;
    public final String c;

    public nb2(ob2 ob2Var, String str, byte b) {
        this.a = b;
        this.b = ob2Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ob2 ob2Var = this.b;
                String str = this.c;
                ob2Var.getClass();
                gl.d3(new nb2(ob2Var, str, (byte) 1));
                return;
            default:
                ob2 ob2Var2 = this.b;
                String str2 = this.c;
                ob2Var2.f = null;
                Utilities.g.c(new co1(ob2Var2, str2, new ArrayList(ob2Var2.h.w), (byte) 17));
                return;
        }
    }
}
