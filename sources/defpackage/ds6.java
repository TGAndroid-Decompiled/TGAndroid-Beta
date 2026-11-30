package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class ds6 implements Runnable {
    public final byte a = 0;
    public final qu6 b;
    public final th7 c;
    public final TLRPC.Message d;

    public ds6(qu6 qu6Var, th7 th7Var, TLRPC.Message message) {
        this.b = qu6Var;
        this.c = th7Var;
        this.d = message;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.d;
        th7 th7Var = this.c;
        qu6 qu6Var = this.b;
        switch (b) {
            case 0:
                qu6Var.getNotificationCenter().k(70, message, th7Var);
                return;
            default:
                ik6 ik6Var = qu6Var.B1;
                HashMap hashMap = qu6Var.A1;
                TLRPC.Message message2 = (TLRPC.Message) hashMap.get(th7Var);
                hashMap.put(th7Var, message);
                ik6 ik6Var2 = qu6Var.z1;
                ArrayList arrayList = (ArrayList) ik6Var2.f(th7Var.a);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(message);
                ik6Var2.k(th7Var.a, arrayList);
                if (a77.v0(message) == 0) {
                    if (message2 != null) {
                        ik6Var.e(message2.id);
                    }
                    ik6Var.k(message.id, th7Var);
                }
                qu6Var.getNotificationCenter().k(70, message, th7Var);
                return;
        }
    }

    public ds6(qu6 qu6Var, TLRPC.Message message, th7 th7Var) {
        this.b = qu6Var;
        this.d = message;
        this.c = th7Var;
    }
}
