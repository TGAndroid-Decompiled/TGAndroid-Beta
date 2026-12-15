package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class cw6 implements Runnable {
    public final byte a = 0;
    public final py6 b;
    public final yl7 c;
    public final TLRPC.Message d;

    public cw6(py6 py6Var, yl7 yl7Var, TLRPC.Message message) {
        this.b = py6Var;
        this.c = yl7Var;
        this.d = message;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.d;
        yl7 yl7Var = this.c;
        py6 py6Var = this.b;
        switch (b) {
            case 0:
                py6Var.getNotificationCenter().k(72, message, yl7Var);
                return;
            default:
                to6 to6Var = py6Var.B1;
                HashMap hashMap = py6Var.A1;
                TLRPC.Message message2 = (TLRPC.Message) hashMap.get(yl7Var);
                hashMap.put(yl7Var, message);
                to6 to6Var2 = py6Var.z1;
                ArrayList arrayList = (ArrayList) to6Var2.f(yl7Var.a);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(message);
                to6Var2.k(yl7Var.a, arrayList);
                if (ab7.v0(message) == 0) {
                    if (message2 != null) {
                        to6Var.e(message2.id);
                    }
                    to6Var.k(message.id, yl7Var);
                }
                py6Var.getNotificationCenter().k(72, message, yl7Var);
                return;
        }
    }

    public cw6(py6 py6Var, TLRPC.Message message, yl7 yl7Var) {
        this.b = py6Var;
        this.d = message;
        this.c = yl7Var;
    }
}
