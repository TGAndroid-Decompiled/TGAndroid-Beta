package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class gw6 implements Runnable {
    public final byte a = 0;
    public final sy6 b;
    public final wl7 c;
    public final TLRPC.Message d;

    public gw6(sy6 sy6Var, wl7 wl7Var, TLRPC.Message message) {
        this.b = sy6Var;
        this.c = wl7Var;
        this.d = message;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.d;
        wl7 wl7Var = this.c;
        sy6 sy6Var = this.b;
        switch (b) {
            case 0:
                sy6Var.getNotificationCenter().k(72, message, wl7Var);
                return;
            default:
                xo6 xo6Var = sy6Var.E1;
                HashMap hashMap = sy6Var.D1;
                TLRPC.Message message2 = (TLRPC.Message) hashMap.get(wl7Var);
                hashMap.put(wl7Var, message);
                xo6 xo6Var2 = sy6Var.C1;
                ArrayList arrayList = (ArrayList) xo6Var2.f(wl7Var.a);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(message);
                xo6Var2.k(wl7Var.a, arrayList);
                if (xa7.w0(message) == 0) {
                    if (message2 != null) {
                        xo6Var.e(message2.id);
                    }
                    xo6Var.k(message.id, wl7Var);
                }
                sy6Var.getNotificationCenter().k(72, message, wl7Var);
                return;
        }
    }

    public gw6(sy6 sy6Var, TLRPC.Message message, wl7 wl7Var) {
        this.b = sy6Var;
        this.d = message;
        this.c = wl7Var;
    }
}
