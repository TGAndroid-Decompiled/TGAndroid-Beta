package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class g40 implements Runnable {
    public final byte a;
    public final i40 b;
    public final String c;

    public g40(i40 i40Var, String str, byte b) {
        this.a = b;
        this.b = i40Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                i40 i40Var = this.b;
                String str = this.c;
                i40Var.f = null;
                nm.h3(new g40(i40Var, str, (byte) 1));
                return;
            default:
                i40 i40Var2 = this.b;
                String str2 = this.c;
                i40Var2.getClass();
                Utilities.g.b(new h40(i40Var2, str2, new ArrayList(i40Var2.n.p2)));
                return;
        }
    }
}
