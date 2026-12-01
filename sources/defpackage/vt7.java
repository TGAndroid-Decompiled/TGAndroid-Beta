package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class vt7 implements Runnable {
    public final byte a;
    public final wt7 b;
    public final String c;

    public vt7(wt7 wt7Var, String str, byte b) {
        this.a = b;
        this.b = wt7Var;
        this.c = str;
    }

    @Override
    public final void run() {
        boolean z = true;
        switch (this.a) {
            case 0:
                wt7 wt7Var = this.b;
                String str = this.c;
                wt7Var.getClass();
                gl.d3(new vt7(wt7Var, str, (byte) 1));
                return;
            default:
                wt7 wt7Var2 = this.b;
                String str2 = this.c;
                i0a i0aVar = wt7Var2.h;
                int i = wt7Var2.n.s;
                i0aVar.g(str2, true, (i == 1 || i == 3) ? false : false, true, false, 0L, false, 0, 0);
                Utilities.g.c(new yg7(wt7Var2, str2, new ArrayList(wt7Var2.n.x), (byte) 16));
                return;
        }
    }
}
