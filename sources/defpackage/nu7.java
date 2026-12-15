package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class nu7 implements Runnable {
    public final byte a;
    public final su7 b;
    public final TLRPC.Message c;

    public nu7(su7 su7Var, TLRPC.Message message, byte b) {
        this.a = b;
        this.b = su7Var;
        this.c = message;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.c;
        su7 su7Var = this.b;
        switch (b) {
            case 0:
                if (su7Var.e(message, su7.l(su7Var.a))) {
                    su7Var.b.a(message);
                    return;
                } else {
                    su7Var.b(message, new nu7(su7Var, message, (byte) 3));
                    return;
                }
            case 1:
                su7Var.getClass();
                su7Var.b(message, new nu7(su7Var, message, (byte) 2));
                return;
            case 2:
                ArrayList arrayList = su7Var.i;
                HashSet hashSet = su7Var.e;
                ms7 ms7Var = su7Var.b;
                String l = su7.l(su7Var.a);
                if (su7Var.e(message, l)) {
                    ms7Var.a(message);
                    return;
                }
                String a = su7.a(message, l);
                if (su7Var.m((String) su7Var.c.get(su7.g(message)), l) && !su7Var.f.contains(a) && !hashSet.contains(a)) {
                    hashSet.add(a);
                    arrayList.add(message);
                    ms7Var.a(message);
                    su7Var.k = message.message.length() + su7Var.k;
                    if (arrayList.size() < 20 && su7Var.k < 32000) {
                        if (su7Var.j == null) {
                            ca7 ca7Var = new ca7(su7Var, (byte) 20);
                            su7Var.j = ca7Var;
                            bm.g3(ca7Var, 80L);
                            return;
                        }
                        return;
                    }
                    ca7 ca7Var2 = su7Var.j;
                    if (ca7Var2 != null) {
                        bm.r(ca7Var2);
                    }
                    su7Var.c();
                    return;
                }
                return;
            default:
                su7Var.b.a(message);
                return;
        }
    }
}
