package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class aw7 implements Runnable {
    public final byte a;
    public final fw7 b;
    public final TLRPC.Message c;

    public aw7(fw7 fw7Var, TLRPC.Message message, byte b) {
        this.a = b;
        this.b = fw7Var;
        this.c = message;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.c;
        fw7 fw7Var = this.b;
        switch (b) {
            case 0:
                if (fw7Var.e(message, fw7.l(fw7Var.a))) {
                    fw7Var.b.a(message);
                    return;
                } else {
                    fw7Var.b(message, new aw7(fw7Var, message, (byte) 3));
                    return;
                }
            case 1:
                fw7Var.getClass();
                fw7Var.b(message, new aw7(fw7Var, message, (byte) 2));
                return;
            case 2:
                ArrayList arrayList = fw7Var.i;
                HashSet hashSet = fw7Var.e;
                yt7 yt7Var = fw7Var.b;
                String l = fw7.l(fw7Var.a);
                if (fw7Var.e(message, l)) {
                    yt7Var.a(message);
                    return;
                }
                String a = fw7.a(message, l);
                if (fw7Var.m((String) fw7Var.c.get(fw7.g(message)), l) && !fw7Var.f.contains(a) && !hashSet.contains(a)) {
                    hashSet.add(a);
                    arrayList.add(message);
                    yt7Var.a(message);
                    fw7Var.k = message.message.length() + fw7Var.k;
                    if (arrayList.size() < 20 && fw7Var.k < 32000) {
                        if (fw7Var.j == null) {
                            kv7 kv7Var = new kv7(fw7Var, (byte) 2);
                            fw7Var.j = kv7Var;
                            nm.i3(kv7Var, 80L);
                            return;
                        }
                        return;
                    }
                    kv7 kv7Var2 = fw7Var.j;
                    if (kv7Var2 != null) {
                        nm.r(kv7Var2);
                    }
                    fw7Var.c();
                    return;
                }
                return;
            default:
                fw7Var.b.a(message);
                return;
        }
    }
}
