package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class b37 implements Runnable {
    public final byte a = 0;
    public final q57 b;
    public final zs7 c;
    public final TLRPC.Message d;

    public b37(q57 q57Var, zs7 zs7Var, TLRPC.Message message) {
        this.b = q57Var;
        this.c = zs7Var;
        this.d = message;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.d;
        zs7 zs7Var = this.c;
        q57 q57Var = this.b;
        switch (b) {
            case 0:
                q57Var.getNotificationCenter().k(72, message, zs7Var);
                return;
            default:
                fv6 fv6Var = q57Var.E1;
                HashMap hashMap = q57Var.D1;
                TLRPC.Message message2 = (TLRPC.Message) hashMap.get(zs7Var);
                hashMap.put(zs7Var, message);
                fv6 fv6Var2 = q57Var.C1;
                ArrayList arrayList = (ArrayList) fv6Var2.f(zs7Var.a);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(message);
                fv6Var2.k(zs7Var.a, arrayList);
                if (vh7.w0(message) == 0) {
                    if (message2 != null) {
                        fv6Var.e(message2.id);
                    }
                    fv6Var.k(message.id, zs7Var);
                }
                q57Var.getNotificationCenter().k(72, message, zs7Var);
                return;
        }
    }

    public b37(q57 q57Var, TLRPC.Message message, zs7 zs7Var) {
        this.b = q57Var;
        this.d = message;
        this.c = zs7Var;
    }
}
