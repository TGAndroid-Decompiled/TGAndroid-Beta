package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class gw7 implements Runnable {
    public final byte a;
    public final hw7 b;
    public final String c;

    public gw7(hw7 hw7Var, String str, byte b) {
        this.a = b;
        this.b = hw7Var;
        this.c = str;
    }

    @Override
    public final void run() {
        boolean z = true;
        switch (this.a) {
            case 0:
                hw7 hw7Var = this.b;
                String str = this.c;
                hw7Var.getClass();
                ul.e3(new gw7(hw7Var, str, (byte) 1));
                return;
            default:
                hw7 hw7Var2 = this.b;
                String str2 = this.c;
                u2a u2aVar = hw7Var2.h;
                int i = hw7Var2.n.s;
                u2aVar.g(str2, true, (i == 1 || i == 3) ? false : false, true, false, 0L, false, 0, 0);
                Utilities.g.b(new ci7((Object) hw7Var2, (Object) str2, new ArrayList(hw7Var2.n.x), (byte) 18));
                return;
        }
    }
}
