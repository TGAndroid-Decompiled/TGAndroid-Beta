package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class bt6 implements Runnable {
    public final byte a = 0;
    public final ov6 b;
    public final ui7 c;
    public final TLRPC.Message d;

    public bt6(ov6 ov6Var, ui7 ui7Var, TLRPC.Message message) {
        this.b = ov6Var;
        this.c = ui7Var;
        this.d = message;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.d;
        ui7 ui7Var = this.c;
        ov6 ov6Var = this.b;
        switch (b) {
            case 0:
                ov6Var.getNotificationCenter().k(70, message, ui7Var);
                return;
            default:
                gl6 gl6Var = ov6Var.B1;
                HashMap hashMap = ov6Var.A1;
                TLRPC.Message message2 = (TLRPC.Message) hashMap.get(ui7Var);
                hashMap.put(ui7Var, message);
                gl6 gl6Var2 = ov6Var.z1;
                ArrayList arrayList = (ArrayList) gl6Var2.f(ui7Var.a);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(message);
                gl6Var2.k(ui7Var.a, arrayList);
                if (a87.v0(message) == 0) {
                    if (message2 != null) {
                        gl6Var.e(message2.id);
                    }
                    gl6Var.k(message.id, ui7Var);
                }
                ov6Var.getNotificationCenter().k(70, message, ui7Var);
                return;
        }
    }

    public bt6(ov6 ov6Var, TLRPC.Message message, ui7 ui7Var) {
        this.b = ov6Var;
        this.d = message;
        this.c = ui7Var;
    }
}
