package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class d58 implements Runnable {
    public final byte a;
    public final e58 b;
    public final String c;

    public d58(e58 e58Var, String str, byte b) {
        this.a = b;
        this.b = e58Var;
        this.c = str;
    }

    @Override
    public final void run() {
        boolean z = true;
        switch (this.a) {
            case 0:
                e58 e58Var = this.b;
                String str = this.c;
                e58Var.getClass();
                cn.g3(new d58(e58Var, str, (byte) 1));
                return;
            default:
                e58 e58Var2 = this.b;
                String str2 = this.c;
                wca wcaVar = e58Var2.h;
                int i = e58Var2.n.s;
                wcaVar.g(str2, true, (i == 1 || i == 3) ? false : false, true, false, 0L, false, 0, 0);
                Utilities.g.b(new gn7(e58Var2, str2, new ArrayList(e58Var2.n.x), (byte) 24));
                return;
        }
    }
}
