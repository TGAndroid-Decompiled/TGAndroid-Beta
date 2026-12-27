package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class m58 implements Runnable {
    public final byte a;
    public final n58 b;
    public final String c;

    public m58(n58 n58Var, String str, byte b) {
        this.a = b;
        this.b = n58Var;
        this.c = str;
    }

    @Override
    public final void run() {
        boolean z = true;
        switch (this.a) {
            case 0:
                n58 n58Var = this.b;
                String str = this.c;
                n58Var.getClass();
                an.h3(new m58(n58Var, str, (byte) 1));
                return;
            default:
                n58 n58Var2 = this.b;
                String str2 = this.c;
                oda odaVar = n58Var2.h;
                int i = n58Var2.n.s;
                odaVar.g(str2, true, (i == 1 || i == 3) ? false : false, true, false, 0L, false, 0, 0);
                Utilities.g.b(new rn7(n58Var2, str2, new ArrayList(n58Var2.n.x), (byte) 24));
                return;
        }
    }
}
