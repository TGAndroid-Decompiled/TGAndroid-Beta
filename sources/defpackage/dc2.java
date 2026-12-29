package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class dc2 implements Runnable {
    public final byte a;
    public final u42 b;
    public final String c;

    public dc2(u42 u42Var, String str, byte b) {
        this.a = b;
        this.b = u42Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                u42 u42Var = this.b;
                String str = this.c;
                u42Var.getClass();
                nm.h3(new dc2(u42Var, str, (byte) 1));
                return;
            default:
                u42 u42Var2 = this.b;
                String str2 = this.c;
                u42Var2.h = null;
                Utilities.g.b(new ip1((Object) u42Var2, str2, (Object) new ArrayList(((ec2) u42Var2.n).w), (byte) 16));
                return;
        }
    }
}
