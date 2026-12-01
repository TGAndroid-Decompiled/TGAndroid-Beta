package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class at6 implements Runnable {
    public final byte a = 0;
    public final nv6 b;
    public final ui7 c;
    public final TLRPC.Message d;

    public at6(nv6 nv6Var, ui7 ui7Var, TLRPC.Message message) {
        this.b = nv6Var;
        this.c = ui7Var;
        this.d = message;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.d;
        ui7 ui7Var = this.c;
        nv6 nv6Var = this.b;
        switch (b) {
            case 0:
                nv6Var.getNotificationCenter().k(70, message, ui7Var);
                return;
            default:
                fl6 fl6Var = nv6Var.B1;
                HashMap hashMap = nv6Var.A1;
                TLRPC.Message message2 = (TLRPC.Message) hashMap.get(ui7Var);
                hashMap.put(ui7Var, message);
                fl6 fl6Var2 = nv6Var.z1;
                ArrayList arrayList = (ArrayList) fl6Var2.f(ui7Var.a);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(message);
                fl6Var2.k(ui7Var.a, arrayList);
                if (z77.v0(message) == 0) {
                    if (message2 != null) {
                        fl6Var.e(message2.id);
                    }
                    fl6Var.k(message.id, ui7Var);
                }
                nv6Var.getNotificationCenter().k(70, message, ui7Var);
                return;
        }
    }

    public at6(nv6 nv6Var, TLRPC.Message message, ui7 ui7Var) {
        this.b = nv6Var;
        this.d = message;
        this.c = ui7Var;
    }
}
