package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class q18 implements Runnable {
    public final byte a;
    public final w18 b;
    public final TLRPC.Message c;

    public q18(w18 w18Var, TLRPC.Message message, byte b) {
        this.a = b;
        this.b = w18Var;
        this.c = message;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.c;
        w18 w18Var = this.b;
        switch (b) {
            case 0:
                if (w18Var.e(message, w18.l(w18Var.a))) {
                    w18Var.b.a(message);
                    return;
                } else {
                    w18Var.b(message, new q18(w18Var, message, (byte) 3));
                    return;
                }
            case 1:
                w18Var.getClass();
                w18Var.b(message, new q18(w18Var, message, (byte) 2));
                return;
            case 2:
                ArrayList arrayList = w18Var.i;
                HashSet hashSet = w18Var.e;
                pz7 pz7Var = w18Var.b;
                String l = w18.l(w18Var.a);
                if (w18Var.e(message, l)) {
                    pz7Var.a(message);
                    return;
                }
                String a = w18.a(message, l);
                if (w18Var.m((String) w18Var.c.get(w18.g(message)), l) && !w18Var.f.contains(a) && !hashSet.contains(a)) {
                    hashSet.add(a);
                    arrayList.add(message);
                    pz7Var.a(message);
                    w18Var.k = message.message.length() + w18Var.k;
                    if (arrayList.size() < 20 && w18Var.k < 32000) {
                        if (w18Var.j == null) {
                            p18 p18Var = new p18(w18Var, (byte) 0);
                            w18Var.j = p18Var;
                            cn.h3(p18Var, 80L);
                            return;
                        }
                        return;
                    }
                    p18 p18Var2 = w18Var.j;
                    if (p18Var2 != null) {
                        cn.r(p18Var2);
                    }
                    w18Var.c();
                    return;
                }
                return;
            default:
                w18Var.b.a(message);
                return;
        }
    }
}
