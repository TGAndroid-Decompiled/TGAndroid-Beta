package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class q08 implements Runnable {
    public final byte a;
    public final v08 b;
    public final TLRPC.Message c;

    public q08(v08 v08Var, TLRPC.Message message, byte b) {
        this.a = b;
        this.b = v08Var;
        this.c = message;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.c;
        v08 v08Var = this.b;
        switch (b) {
            case 0:
                if (v08Var.e(message, v08.l(v08Var.a))) {
                    v08Var.b.a(message);
                    return;
                } else {
                    v08Var.b(message, new q08(v08Var, message, (byte) 3));
                    return;
                }
            case 1:
                v08Var.getClass();
                v08Var.b(message, new q08(v08Var, message, (byte) 2));
                return;
            case 2:
                ArrayList arrayList = v08Var.i;
                HashSet hashSet = v08Var.e;
                ry7 ry7Var = v08Var.b;
                String l = v08.l(v08Var.a);
                if (v08Var.e(message, l)) {
                    ry7Var.a(message);
                    return;
                }
                String a = v08.a(message, l);
                if (v08Var.m((String) v08Var.c.get(v08.g(message)), l) && !v08Var.f.contains(a) && !hashSet.contains(a)) {
                    hashSet.add(a);
                    arrayList.add(message);
                    ry7Var.a(message);
                    v08Var.k = message.message.length() + v08Var.k;
                    if (arrayList.size() < 20 && v08Var.k < 32000) {
                        if (v08Var.j == null) {
                            vf7 vf7Var = new vf7(v08Var, (byte) 22);
                            v08Var.j = vf7Var;
                            cm.g3(vf7Var, 80L);
                            return;
                        }
                        return;
                    }
                    vf7 vf7Var2 = v08Var.j;
                    if (vf7Var2 != null) {
                        cm.r(vf7Var2);
                    }
                    v08Var.c();
                    return;
                }
                return;
            default:
                v08Var.b.a(message);
                return;
        }
    }
}
