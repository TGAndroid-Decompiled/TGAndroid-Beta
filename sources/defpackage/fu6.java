package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class fu6 implements Runnable {
    public final byte a = 0;
    public final sw6 b;
    public final zj7 c;
    public final TLRPC.Message d;

    public fu6(sw6 sw6Var, zj7 zj7Var, TLRPC.Message message) {
        this.b = sw6Var;
        this.c = zj7Var;
        this.d = message;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.d;
        zj7 zj7Var = this.c;
        sw6 sw6Var = this.b;
        switch (b) {
            case 0:
                sw6Var.getNotificationCenter().k(72, message, zj7Var);
                return;
            default:
                lm6 lm6Var = sw6Var.B1;
                HashMap hashMap = sw6Var.A1;
                TLRPC.Message message2 = (TLRPC.Message) hashMap.get(zj7Var);
                hashMap.put(zj7Var, message);
                lm6 lm6Var2 = sw6Var.z1;
                ArrayList arrayList = (ArrayList) lm6Var2.f(zj7Var.a);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(message);
                lm6Var2.k(zj7Var.a, arrayList);
                if (e97.v0(message) == 0) {
                    if (message2 != null) {
                        lm6Var.e(message2.id);
                    }
                    lm6Var.k(message.id, zj7Var);
                }
                sw6Var.getNotificationCenter().k(72, message, zj7Var);
                return;
        }
    }

    public fu6(sw6 sw6Var, TLRPC.Message message, zj7 zj7Var) {
        this.b = sw6Var;
        this.d = message;
        this.c = zj7Var;
    }
}
