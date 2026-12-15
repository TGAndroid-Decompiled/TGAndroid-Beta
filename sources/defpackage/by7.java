package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class by7 implements Runnable {
    public final byte a;
    public final cy7 b;
    public final String c;

    public by7(cy7 cy7Var, String str, byte b) {
        this.a = b;
        this.b = cy7Var;
        this.c = str;
    }

    @Override
    public final void run() {
        boolean z = true;
        switch (this.a) {
            case 0:
                cy7 cy7Var = this.b;
                String str = this.c;
                cy7Var.getClass();
                bm.f3(new by7(cy7Var, str, (byte) 1));
                return;
            default:
                cy7 cy7Var2 = this.b;
                String str2 = this.c;
                s4a s4aVar = cy7Var2.h;
                int i = cy7Var2.n.s;
                s4aVar.g(str2, true, (i == 1 || i == 3) ? false : false, true, false, 0L, false, 0, 0);
                Utilities.g.b(new ij7(cy7Var2, str2, new ArrayList(cy7Var2.n.x), (byte) 19));
                return;
        }
    }
}
