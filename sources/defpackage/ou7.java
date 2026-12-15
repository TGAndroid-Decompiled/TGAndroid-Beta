package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class ou7 implements Runnable {
    public final byte a;
    public final tu7 b;
    public final TLRPC.Message c;

    public ou7(tu7 tu7Var, TLRPC.Message message, byte b) {
        this.a = b;
        this.b = tu7Var;
        this.c = message;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.c;
        tu7 tu7Var = this.b;
        switch (b) {
            case 0:
                if (tu7Var.e(message, tu7.l(tu7Var.a))) {
                    tu7Var.b.a(message);
                    return;
                } else {
                    tu7Var.b(message, new ou7(tu7Var, message, (byte) 3));
                    return;
                }
            case 1:
                tu7Var.getClass();
                tu7Var.b(message, new ou7(tu7Var, message, (byte) 2));
                return;
            case 2:
                ArrayList arrayList = tu7Var.i;
                HashSet hashSet = tu7Var.e;
                ns7 ns7Var = tu7Var.b;
                String l = tu7.l(tu7Var.a);
                if (tu7Var.e(message, l)) {
                    ns7Var.a(message);
                    return;
                }
                String a = tu7.a(message, l);
                if (tu7Var.m((String) tu7Var.c.get(tu7.g(message)), l) && !tu7Var.f.contains(a) && !hashSet.contains(a)) {
                    hashSet.add(a);
                    arrayList.add(message);
                    ns7Var.a(message);
                    tu7Var.k = message.message.length() + tu7Var.k;
                    if (arrayList.size() < 20 && tu7Var.k < 32000) {
                        if (tu7Var.j == null) {
                            da7 da7Var = new da7(tu7Var, (byte) 20);
                            tu7Var.j = da7Var;
                            bm.g3(da7Var, 80L);
                            return;
                        }
                        return;
                    }
                    da7 da7Var2 = tu7Var.j;
                    if (da7Var2 != null) {
                        bm.r(da7Var2);
                    }
                    tu7Var.c();
                    return;
                }
                return;
            default:
                tu7Var.b.a(message);
                return;
        }
    }
}
