package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class qv6 implements Runnable {
    public final byte a = 1;
    public final dy6 b;
    public final ll7 c;
    public final TLRPC.Message d;

    public qv6(dy6 dy6Var, ll7 ll7Var, TLRPC.Message message) {
        this.b = dy6Var;
        this.c = ll7Var;
        this.d = message;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.d;
        ll7 ll7Var = this.c;
        dy6 dy6Var = this.b;
        switch (b) {
            case 0:
                dy6Var.getNotificationCenter().k(72, message, ll7Var);
                return;
            default:
                wn6 wn6Var = dy6Var.B1;
                HashMap hashMap = dy6Var.A1;
                TLRPC.Message message2 = (TLRPC.Message) hashMap.get(ll7Var);
                hashMap.put(ll7Var, message);
                wn6 wn6Var2 = dy6Var.z1;
                ArrayList arrayList = (ArrayList) wn6Var2.f(ll7Var.a);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(message);
                wn6Var2.k(ll7Var.a, arrayList);
                if (pa7.v0(message) == 0) {
                    if (message2 != null) {
                        wn6Var.e(message2.id);
                    }
                    wn6Var.k(message.id, ll7Var);
                }
                dy6Var.getNotificationCenter().k(72, message, ll7Var);
                return;
        }
    }

    public qv6(dy6 dy6Var, TLRPC.Message message, ll7 ll7Var) {
        this.b = dy6Var;
        this.d = message;
        this.c = ll7Var;
    }
}
