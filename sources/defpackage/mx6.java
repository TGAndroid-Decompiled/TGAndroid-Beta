package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class mx6 implements Runnable {
    public final byte a = 1;
    public final zz6 b;
    public final bn7 c;
    public final TLRPC.Message d;

    public mx6(zz6 zz6Var, bn7 bn7Var, TLRPC.Message message) {
        this.b = zz6Var;
        this.c = bn7Var;
        this.d = message;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.d;
        bn7 bn7Var = this.c;
        zz6 zz6Var = this.b;
        switch (b) {
            case 0:
                zz6Var.getNotificationCenter().k(72, message, bn7Var);
                return;
            default:
                sp6 sp6Var = zz6Var.E1;
                HashMap hashMap = zz6Var.D1;
                TLRPC.Message message2 = (TLRPC.Message) hashMap.get(bn7Var);
                hashMap.put(bn7Var, message);
                sp6 sp6Var2 = zz6Var.C1;
                ArrayList arrayList = (ArrayList) sp6Var2.f(bn7Var.a);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(message);
                sp6Var2.k(bn7Var.a, arrayList);
                if (dc7.w0(message) == 0) {
                    if (message2 != null) {
                        sp6Var.e(message2.id);
                    }
                    sp6Var.k(message.id, bn7Var);
                }
                zz6Var.getNotificationCenter().k(72, message, bn7Var);
                return;
        }
    }

    public mx6(zz6 zz6Var, TLRPC.Message message, bn7 bn7Var) {
        this.b = zz6Var;
        this.d = message;
        this.c = bn7Var;
    }
}
