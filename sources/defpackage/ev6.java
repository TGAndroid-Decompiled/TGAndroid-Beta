package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class ev6 implements Runnable {
    public final byte a = 0;
    public final rx6 b;
    public final yk7 c;
    public final TLRPC.Message d;

    public ev6(rx6 rx6Var, yk7 yk7Var, TLRPC.Message message) {
        this.b = rx6Var;
        this.c = yk7Var;
        this.d = message;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.d;
        yk7 yk7Var = this.c;
        rx6 rx6Var = this.b;
        switch (b) {
            case 0:
                rx6Var.getNotificationCenter().k(72, message, yk7Var);
                return;
            default:
                vn6 vn6Var = rx6Var.B1;
                HashMap hashMap = rx6Var.A1;
                TLRPC.Message message2 = (TLRPC.Message) hashMap.get(yk7Var);
                hashMap.put(yk7Var, message);
                vn6 vn6Var2 = rx6Var.z1;
                ArrayList arrayList = (ArrayList) vn6Var2.f(yk7Var.a);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(message);
                vn6Var2.k(yk7Var.a, arrayList);
                if (ca7.v0(message) == 0) {
                    if (message2 != null) {
                        vn6Var.e(message2.id);
                    }
                    vn6Var.k(message.id, yk7Var);
                }
                rx6Var.getNotificationCenter().k(72, message, yk7Var);
                return;
        }
    }

    public ev6(rx6 rx6Var, TLRPC.Message message, yk7 yk7Var) {
        this.b = rx6Var;
        this.d = message;
        this.c = yk7Var;
    }
}
