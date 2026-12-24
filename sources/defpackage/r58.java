package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class r58 implements Runnable {
    public final byte a;
    public final s58 b;
    public final String c;

    public r58(s58 s58Var, String str, byte b) {
        this.a = b;
        this.b = s58Var;
        this.c = str;
    }

    @Override
    public final void run() {
        boolean z = true;
        switch (this.a) {
            case 0:
                s58 s58Var = this.b;
                String str = this.c;
                s58Var.getClass();
                cn.g3(new r58(s58Var, str, (byte) 1));
                return;
            default:
                s58 s58Var2 = this.b;
                String str2 = this.c;
                wda wdaVar = s58Var2.h;
                int i = s58Var2.n.s;
                wdaVar.g(str2, true, (i == 1 || i == 3) ? false : false, true, false, 0L, false, 0, 0);
                Utilities.g.b(new vn7(s58Var2, str2, new ArrayList(s58Var2.n.x), (byte) 24));
                return;
        }
    }
}
