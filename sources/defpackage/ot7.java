package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class ot7 implements Runnable {
    public final byte a;
    public final tt7 b;
    public final TLRPC.Message c;

    public ot7(tt7 tt7Var, TLRPC.Message message, byte b) {
        this.a = b;
        this.b = tt7Var;
        this.c = message;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.c;
        tt7 tt7Var = this.b;
        switch (b) {
            case 0:
                if (tt7Var.e(message, tt7.l(tt7Var.a))) {
                    tt7Var.b.a(message);
                    return;
                } else {
                    tt7Var.b(message, new ot7(tt7Var, message, (byte) 3));
                    return;
                }
            case 1:
                tt7Var.getClass();
                tt7Var.b(message, new ot7(tt7Var, message, (byte) 2));
                return;
            case 2:
                ArrayList arrayList = tt7Var.i;
                HashSet hashSet = tt7Var.e;
                nr7 nr7Var = tt7Var.b;
                String l = tt7.l(tt7Var.a);
                if (tt7Var.e(message, l)) {
                    nr7Var.a(message);
                    return;
                }
                String a = tt7.a(message, l);
                if (tt7Var.m((String) tt7Var.c.get(tt7.g(message)), l) && !tt7Var.f.contains(a) && !hashSet.contains(a)) {
                    hashSet.add(a);
                    arrayList.add(message);
                    nr7Var.a(message);
                    tt7Var.k = message.message.length() + tt7Var.k;
                    if (arrayList.size() < 20 && tt7Var.k < 32000) {
                        if (tt7Var.j == null) {
                            qa7 qa7Var = new qa7(tt7Var, (byte) 19);
                            tt7Var.j = qa7Var;
                            am.g3(qa7Var, 80L);
                            return;
                        }
                        return;
                    }
                    qa7 qa7Var2 = tt7Var.j;
                    if (qa7Var2 != null) {
                        am.r(qa7Var2);
                    }
                    tt7Var.c();
                    return;
                }
                return;
            default:
                tt7Var.b.a(message);
                return;
        }
    }
}
