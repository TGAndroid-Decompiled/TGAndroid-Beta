package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class vr6 implements Runnable {
    public final byte a = 1;
    public final iu6 b;
    public final mh7 c;
    public final TLRPC.Message d;

    public vr6(iu6 iu6Var, mh7 mh7Var, TLRPC.Message message) {
        this.b = iu6Var;
        this.c = mh7Var;
        this.d = message;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.d;
        mh7 mh7Var = this.c;
        iu6 iu6Var = this.b;
        switch (b) {
            case 0:
                iu6Var.getNotificationCenter().k(70, message, mh7Var);
                return;
            default:
                zj6 zj6Var = iu6Var.B1;
                HashMap hashMap = iu6Var.A1;
                TLRPC.Message message2 = (TLRPC.Message) hashMap.get(mh7Var);
                hashMap.put(mh7Var, message);
                zj6 zj6Var2 = iu6Var.z1;
                ArrayList arrayList = (ArrayList) zj6Var2.f(mh7Var.a);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(message);
                zj6Var2.k(mh7Var.a, arrayList);
                if (s67.v0(message) == 0) {
                    if (message2 != null) {
                        zj6Var.e(message2.id);
                    }
                    zj6Var.k(message.id, mh7Var);
                }
                iu6Var.getNotificationCenter().k(70, message, mh7Var);
                return;
        }
    }

    public vr6(iu6 iu6Var, TLRPC.Message message, mh7 mh7Var) {
        this.b = iu6Var;
        this.d = message;
        this.c = mh7Var;
    }
}
