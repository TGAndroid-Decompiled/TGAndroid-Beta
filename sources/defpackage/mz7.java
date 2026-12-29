package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class mz7 implements Runnable {
    public final byte a;
    public final nz7 b;
    public final String c;

    public mz7(nz7 nz7Var, String str, byte b) {
        this.a = b;
        this.b = nz7Var;
        this.c = str;
    }

    @Override
    public final void run() {
        boolean z = true;
        switch (this.a) {
            case 0:
                nz7 nz7Var = this.b;
                String str = this.c;
                nz7Var.getClass();
                nm.h3(new mz7(nz7Var, str, (byte) 1));
                return;
            default:
                nz7 nz7Var2 = this.b;
                String str2 = this.c;
                q5a q5aVar = nz7Var2.h;
                int i = nz7Var2.n.s;
                q5aVar.g(str2, true, (i == 1 || i == 3) ? false : false, true, false, 0L, false, 0, 0);
                Utilities.g.b(new kh7(nz7Var2, str2, new ArrayList(nz7Var2.n.x), (byte) 26));
                return;
        }
    }
}
