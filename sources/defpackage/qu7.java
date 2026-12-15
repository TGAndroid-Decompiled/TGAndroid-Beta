package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class qu7 implements Runnable {
    public final byte a;
    public final vu7 b;
    public final TLRPC.Message c;

    public qu7(vu7 vu7Var, TLRPC.Message message, byte b) {
        this.a = b;
        this.b = vu7Var;
        this.c = message;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.c;
        vu7 vu7Var = this.b;
        switch (b) {
            case 0:
                if (vu7Var.e(message, vu7.l(vu7Var.a))) {
                    vu7Var.b.a(message);
                    return;
                } else {
                    vu7Var.b(message, new qu7(vu7Var, message, (byte) 3));
                    return;
                }
            case 1:
                vu7Var.getClass();
                vu7Var.b(message, new qu7(vu7Var, message, (byte) 2));
                return;
            case 2:
                ArrayList arrayList = vu7Var.i;
                HashSet hashSet = vu7Var.e;
                ps7 ps7Var = vu7Var.b;
                String l = vu7.l(vu7Var.a);
                if (vu7Var.e(message, l)) {
                    ps7Var.a(message);
                    return;
                }
                String a = vu7.a(message, l);
                if (vu7Var.m((String) vu7Var.c.get(vu7.g(message)), l) && !vu7Var.f.contains(a) && !hashSet.contains(a)) {
                    hashSet.add(a);
                    arrayList.add(message);
                    ps7Var.a(message);
                    vu7Var.k = message.message.length() + vu7Var.k;
                    if (arrayList.size() < 20 && vu7Var.k < 32000) {
                        if (vu7Var.j == null) {
                            da7 da7Var = new da7(vu7Var, (byte) 21);
                            vu7Var.j = da7Var;
                            bm.g3(da7Var, 80L);
                            return;
                        }
                        return;
                    }
                    da7 da7Var2 = vu7Var.j;
                    if (da7Var2 != null) {
                        bm.r(da7Var2);
                    }
                    vu7Var.c();
                    return;
                }
                return;
            default:
                vu7Var.b.a(message);
                return;
        }
    }
}
