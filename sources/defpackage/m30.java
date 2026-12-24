package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class m30 implements Runnable {
    public final byte a;
    public final o30 b;
    public final String c;

    public m30(o30 o30Var, String str, byte b) {
        this.a = b;
        this.b = o30Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                o30 o30Var = this.b;
                String str = this.c;
                o30Var.f = null;
                bm.g3(new m30(o30Var, str, (byte) 1));
                return;
            default:
                o30 o30Var2 = this.b;
                String str2 = this.c;
                o30Var2.getClass();
                Utilities.g.b(new n30(o30Var2, str2, new ArrayList(o30Var2.n.m2)));
                return;
        }
    }
}
