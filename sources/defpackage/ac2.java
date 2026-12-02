package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class ac2 implements Runnable {
    public final byte a;
    public final bc2 b;
    public final String c;

    public ac2(bc2 bc2Var, String str, byte b) {
        this.a = b;
        this.b = bc2Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                bc2 bc2Var = this.b;
                String str = this.c;
                bc2Var.getClass();
                ol.d3(new ac2(bc2Var, str, (byte) 1));
                return;
            default:
                bc2 bc2Var2 = this.b;
                String str2 = this.c;
                bc2Var2.f = null;
                Utilities.g.c(new po1(bc2Var2, str2, new ArrayList(bc2Var2.h.w), (byte) 17));
                return;
        }
    }
}
