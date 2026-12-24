package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class tv7 implements Runnable {
    public final byte a;
    public final yv7 b;
    public final TLRPC.Message c;

    public tv7(yv7 yv7Var, TLRPC.Message message, byte b) {
        this.a = b;
        this.b = yv7Var;
        this.c = message;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.c;
        yv7 yv7Var = this.b;
        switch (b) {
            case 0:
                if (yv7Var.e(message, yv7.l(yv7Var.a))) {
                    yv7Var.b.a(message);
                    return;
                } else {
                    yv7Var.b(message, new tv7(yv7Var, message, (byte) 3));
                    return;
                }
            case 1:
                yv7Var.getClass();
                yv7Var.b(message, new tv7(yv7Var, message, (byte) 2));
                return;
            case 2:
                ArrayList arrayList = yv7Var.i;
                HashSet hashSet = yv7Var.e;
                rt7 rt7Var = yv7Var.b;
                String l = yv7.l(yv7Var.a);
                if (yv7Var.e(message, l)) {
                    rt7Var.a(message);
                    return;
                }
                String a = yv7.a(message, l);
                if (yv7Var.m((String) yv7Var.c.get(yv7.g(message)), l) && !yv7Var.f.contains(a) && !hashSet.contains(a)) {
                    hashSet.add(a);
                    arrayList.add(message);
                    rt7Var.a(message);
                    yv7Var.k = message.message.length() + yv7Var.k;
                    if (arrayList.size() < 20 && yv7Var.k < 32000) {
                        if (yv7Var.j == null) {
                            hb7 hb7Var = new hb7(yv7Var, (byte) 20);
                            yv7Var.j = hb7Var;
                            bm.h3(hb7Var, 80L);
                            return;
                        }
                        return;
                    }
                    hb7 hb7Var2 = yv7Var.j;
                    if (hb7Var2 != null) {
                        bm.r(hb7Var2);
                    }
                    yv7Var.c();
                    return;
                }
                return;
            default:
                yv7Var.b.a(message);
                return;
        }
    }
}
