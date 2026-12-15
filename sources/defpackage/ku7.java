package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class ku7 implements Runnable {
    public final byte a;
    public final pu7 b;
    public final TLRPC.Message c;

    public ku7(pu7 pu7Var, TLRPC.Message message, byte b) {
        this.a = b;
        this.b = pu7Var;
        this.c = message;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.c;
        pu7 pu7Var = this.b;
        switch (b) {
            case 0:
                if (pu7Var.e(message, pu7.l(pu7Var.a))) {
                    pu7Var.b.a(message);
                    return;
                } else {
                    pu7Var.b(message, new ku7(pu7Var, message, (byte) 3));
                    return;
                }
            case 1:
                pu7Var.getClass();
                pu7Var.b(message, new ku7(pu7Var, message, (byte) 2));
                return;
            case 2:
                ArrayList arrayList = pu7Var.i;
                HashSet hashSet = pu7Var.e;
                js7 js7Var = pu7Var.b;
                String l = pu7.l(pu7Var.a);
                if (pu7Var.e(message, l)) {
                    js7Var.a(message);
                    return;
                }
                String a = pu7.a(message, l);
                if (pu7Var.m((String) pu7Var.c.get(pu7.g(message)), l) && !pu7Var.f.contains(a) && !hashSet.contains(a)) {
                    hashSet.add(a);
                    arrayList.add(message);
                    js7Var.a(message);
                    pu7Var.k = message.message.length() + pu7Var.k;
                    if (arrayList.size() < 20 && pu7Var.k < 32000) {
                        if (pu7Var.j == null) {
                            z97 z97Var = new z97(pu7Var, (byte) 20);
                            pu7Var.j = z97Var;
                            bm.g3(z97Var, 80L);
                            return;
                        }
                        return;
                    }
                    z97 z97Var2 = pu7Var.j;
                    if (z97Var2 != null) {
                        bm.r(z97Var2);
                    }
                    pu7Var.c();
                    return;
                }
                return;
            default:
                pu7Var.b.a(message);
                return;
        }
    }
}
