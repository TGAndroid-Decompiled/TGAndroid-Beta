package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class pb2 implements Runnable {
    public final byte a;
    public final qb2 b;
    public final String c;

    public pb2(qb2 qb2Var, String str, byte b) {
        this.a = b;
        this.b = qb2Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                qb2 qb2Var = this.b;
                String str = this.c;
                qb2Var.getClass();
                hm.c3(new pb2(qb2Var, str, (byte) 1));
                return;
            default:
                qb2 qb2Var2 = this.b;
                String str2 = this.c;
                qb2Var2.f = null;
                Utilities.g.c(new oo1(qb2Var2, str2, new ArrayList(qb2Var2.h.w), (byte) 18));
                return;
        }
    }
}
