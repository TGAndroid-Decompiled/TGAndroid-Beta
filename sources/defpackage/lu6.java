package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class lu6 implements Runnable {
    public final byte a = 1;
    public final yw6 b;
    public final fk7 c;
    public final TLRPC.Message d;

    public lu6(yw6 yw6Var, fk7 fk7Var, TLRPC.Message message) {
        this.b = yw6Var;
        this.c = fk7Var;
        this.d = message;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.d;
        fk7 fk7Var = this.c;
        yw6 yw6Var = this.b;
        switch (b) {
            case 0:
                yw6Var.getNotificationCenter().k(72, message, fk7Var);
                return;
            default:
                qm6 qm6Var = yw6Var.B1;
                HashMap hashMap = yw6Var.A1;
                TLRPC.Message message2 = (TLRPC.Message) hashMap.get(fk7Var);
                hashMap.put(fk7Var, message);
                qm6 qm6Var2 = yw6Var.z1;
                ArrayList arrayList = (ArrayList) qm6Var2.f(fk7Var.a);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(message);
                qm6Var2.k(fk7Var.a, arrayList);
                if (k97.v0(message) == 0) {
                    if (message2 != null) {
                        qm6Var.e(message2.id);
                    }
                    qm6Var.k(message.id, fk7Var);
                }
                yw6Var.getNotificationCenter().k(72, message, fk7Var);
                return;
        }
    }

    public lu6(yw6 yw6Var, TLRPC.Message message, fk7 fk7Var) {
        this.b = yw6Var;
        this.d = message;
        this.c = fk7Var;
    }
}
