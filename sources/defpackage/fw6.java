package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class fw6 implements Runnable {
    public final byte a = 1;
    public final sy6 b;
    public final bm7 c;
    public final TLRPC.Message d;

    public fw6(sy6 sy6Var, bm7 bm7Var, TLRPC.Message message) {
        this.b = sy6Var;
        this.c = bm7Var;
        this.d = message;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.d;
        bm7 bm7Var = this.c;
        sy6 sy6Var = this.b;
        switch (b) {
            case 0:
                sy6Var.getNotificationCenter().k(72, message, bm7Var);
                return;
            default:
                wo6 wo6Var = sy6Var.B1;
                HashMap hashMap = sy6Var.A1;
                TLRPC.Message message2 = (TLRPC.Message) hashMap.get(bm7Var);
                hashMap.put(bm7Var, message);
                wo6 wo6Var2 = sy6Var.z1;
                ArrayList arrayList = (ArrayList) wo6Var2.f(bm7Var.a);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(message);
                wo6Var2.k(bm7Var.a, arrayList);
                if (db7.v0(message) == 0) {
                    if (message2 != null) {
                        wo6Var.e(message2.id);
                    }
                    wo6Var.k(message.id, bm7Var);
                }
                sy6Var.getNotificationCenter().k(72, message, bm7Var);
                return;
        }
    }

    public fw6(sy6 sy6Var, TLRPC.Message message, bm7 bm7Var) {
        this.b = sy6Var;
        this.d = message;
        this.c = bm7Var;
    }
}
