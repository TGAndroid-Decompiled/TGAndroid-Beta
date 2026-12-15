package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class dw6 implements Runnable {
    public final byte a = 0;
    public final qy6 b;
    public final zl7 c;
    public final TLRPC.Message d;

    public dw6(qy6 qy6Var, zl7 zl7Var, TLRPC.Message message) {
        this.b = qy6Var;
        this.c = zl7Var;
        this.d = message;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.d;
        zl7 zl7Var = this.c;
        qy6 qy6Var = this.b;
        switch (b) {
            case 0:
                qy6Var.getNotificationCenter().k(72, message, zl7Var);
                return;
            default:
                uo6 uo6Var = qy6Var.B1;
                HashMap hashMap = qy6Var.A1;
                TLRPC.Message message2 = (TLRPC.Message) hashMap.get(zl7Var);
                hashMap.put(zl7Var, message);
                uo6 uo6Var2 = qy6Var.z1;
                ArrayList arrayList = (ArrayList) uo6Var2.f(zl7Var.a);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(message);
                uo6Var2.k(zl7Var.a, arrayList);
                if (bb7.v0(message) == 0) {
                    if (message2 != null) {
                        uo6Var.e(message2.id);
                    }
                    uo6Var.k(message.id, zl7Var);
                }
                qy6Var.getNotificationCenter().k(72, message, zl7Var);
                return;
        }
    }

    public dw6(qy6 qy6Var, TLRPC.Message message, zl7 zl7Var) {
        this.b = qy6Var;
        this.d = message;
        this.c = zl7Var;
    }
}
