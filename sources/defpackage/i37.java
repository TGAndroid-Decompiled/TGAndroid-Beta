package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class i37 implements Runnable {
    public final byte a = 1;
    public final x57 b;
    public final dt7 c;
    public final TLRPC.Message d;

    public i37(x57 x57Var, dt7 dt7Var, TLRPC.Message message) {
        this.b = x57Var;
        this.c = dt7Var;
        this.d = message;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.d;
        dt7 dt7Var = this.c;
        x57 x57Var = this.b;
        switch (b) {
            case 0:
                x57Var.getNotificationCenter().k(72, message, dt7Var);
                return;
            default:
                mv6 mv6Var = x57Var.E1;
                HashMap hashMap = x57Var.D1;
                TLRPC.Message message2 = (TLRPC.Message) hashMap.get(dt7Var);
                hashMap.put(dt7Var, message);
                mv6 mv6Var2 = x57Var.C1;
                ArrayList arrayList = (ArrayList) mv6Var2.f(dt7Var.a);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(message);
                mv6Var2.k(dt7Var.a, arrayList);
                if (fi7.w0(message) == 0) {
                    if (message2 != null) {
                        mv6Var.e(message2.id);
                    }
                    mv6Var.k(message.id, dt7Var);
                }
                x57Var.getNotificationCenter().k(72, message, dt7Var);
                return;
        }
    }

    public i37(x57 x57Var, TLRPC.Message message, dt7 dt7Var) {
        this.b = x57Var;
        this.d = message;
        this.c = dt7Var;
    }
}
