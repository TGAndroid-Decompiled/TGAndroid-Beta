package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class vt6 implements Runnable {
    public final byte a = 1;
    public final iw6 b;
    public final oj7 c;
    public final TLRPC.Message d;

    public vt6(iw6 iw6Var, oj7 oj7Var, TLRPC.Message message) {
        this.b = iw6Var;
        this.c = oj7Var;
        this.d = message;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.d;
        oj7 oj7Var = this.c;
        iw6 iw6Var = this.b;
        switch (b) {
            case 0:
                iw6Var.getNotificationCenter().k(70, message, oj7Var);
                return;
            default:
                bm6 bm6Var = iw6Var.B1;
                HashMap hashMap = iw6Var.A1;
                TLRPC.Message message2 = (TLRPC.Message) hashMap.get(oj7Var);
                hashMap.put(oj7Var, message);
                bm6 bm6Var2 = iw6Var.z1;
                ArrayList arrayList = (ArrayList) bm6Var2.f(oj7Var.a);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(message);
                bm6Var2.k(oj7Var.a, arrayList);
                if (u87.v0(message) == 0) {
                    if (message2 != null) {
                        bm6Var.e(message2.id);
                    }
                    bm6Var.k(message.id, oj7Var);
                }
                iw6Var.getNotificationCenter().k(70, message, oj7Var);
                return;
        }
    }

    public vt6(iw6 iw6Var, TLRPC.Message message, oj7 oj7Var) {
        this.b = iw6Var;
        this.d = message;
        this.c = oj7Var;
    }
}
