package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class os7 implements Runnable {
    public final byte a;
    public final ts7 b;
    public final TLRPC.Message c;

    public os7(ts7 ts7Var, TLRPC.Message message, byte b) {
        this.a = b;
        this.b = ts7Var;
        this.c = message;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.c;
        ts7 ts7Var = this.b;
        switch (b) {
            case 0:
                if (ts7Var.e(message, ts7.l(ts7Var.a))) {
                    ts7Var.b.a(message);
                    return;
                } else {
                    ts7Var.b(message, new os7(ts7Var, message, (byte) 3));
                    return;
                }
            case 1:
                ts7Var.getClass();
                ts7Var.b(message, new os7(ts7Var, message, (byte) 2));
                return;
            case 2:
                ArrayList arrayList = ts7Var.i;
                HashSet hashSet = ts7Var.e;
                mq7 mq7Var = ts7Var.b;
                String l = ts7.l(ts7Var.a);
                if (ts7Var.e(message, l)) {
                    mq7Var.a(message);
                    return;
                }
                String a = ts7.a(message, l);
                if (ts7Var.m((String) ts7Var.c.get(ts7.g(message)), l) && !ts7Var.f.contains(a) && !hashSet.contains(a)) {
                    hashSet.add(a);
                    arrayList.add(message);
                    mq7Var.a(message);
                    ts7Var.k = message.message.length() + ts7Var.k;
                    if (arrayList.size() < 20 && ts7Var.k < 32000) {
                        if (ts7Var.j == null) {
                            ob7 ob7Var = new ob7(ts7Var, (byte) 16);
                            ts7Var.j = ob7Var;
                            pl.f3(ob7Var, 80L);
                            return;
                        }
                        return;
                    }
                    ob7 ob7Var2 = ts7Var.j;
                    if (ob7Var2 != null) {
                        pl.r(ob7Var2);
                    }
                    ts7Var.c();
                    return;
                }
                return;
            default:
                ts7Var.b.a(message);
                return;
        }
    }
}
