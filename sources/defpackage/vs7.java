package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class vs7 implements Runnable {
    public final byte a;
    public final at7 b;
    public final TLRPC.Message c;

    public vs7(at7 at7Var, TLRPC.Message message, byte b) {
        this.a = b;
        this.b = at7Var;
        this.c = message;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.c;
        at7 at7Var = this.b;
        switch (b) {
            case 0:
                if (at7Var.e(message, at7.l(at7Var.a))) {
                    at7Var.b.a(message);
                    return;
                } else {
                    at7Var.b(message, new vs7(at7Var, message, (byte) 3));
                    return;
                }
            case 1:
                at7Var.getClass();
                at7Var.b(message, new vs7(at7Var, message, (byte) 2));
                return;
            case 2:
                ArrayList arrayList = at7Var.i;
                HashSet hashSet = at7Var.e;
                sq7 sq7Var = at7Var.b;
                String l = at7.l(at7Var.a);
                if (at7Var.e(message, l)) {
                    sq7Var.a(message);
                    return;
                }
                String a = at7.a(message, l);
                if (at7Var.m((String) at7Var.c.get(at7.g(message)), l) && !at7Var.f.contains(a) && !hashSet.contains(a)) {
                    hashSet.add(a);
                    arrayList.add(message);
                    sq7Var.a(message);
                    at7Var.k = message.message.length() + at7Var.k;
                    if (arrayList.size() < 20 && at7Var.k < 32000) {
                        if (at7Var.j == null) {
                            ub7 ub7Var = new ub7(at7Var, (byte) 17);
                            at7Var.j = ub7Var;
                            ul.f3(ub7Var, 80L);
                            return;
                        }
                        return;
                    }
                    ub7 ub7Var2 = at7Var.j;
                    if (ub7Var2 != null) {
                        ul.r(ub7Var2);
                    }
                    at7Var.c();
                    return;
                }
                return;
            default:
                at7Var.b.a(message);
                return;
        }
    }
}
