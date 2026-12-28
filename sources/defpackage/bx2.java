package defpackage;

import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class bx2 implements Runnable {
    public final byte a;
    public final hx2 b;
    public final HashMap c;
    public final HashMap d;

    public bx2(hx2 hx2Var, HashMap hashMap, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = hx2Var;
        this.c = hashMap;
        this.d = hashMap2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                hx2 hx2Var = this.b;
                Utilities.e.b(new bx2(hx2Var, this.c, this.d, (byte) 1));
                if (!hx2Var.e) {
                    hx2Var.e = true;
                    xl7 messagesStorage = hx2Var.getMessagesStorage();
                    messagesStorage.a.b(new tk7(messagesStorage, false, (byte) 0));
                    return;
                }
                return;
            default:
                hx2 hx2Var2 = this.b;
                HashMap hashMap = this.c;
                HashMap hashMap2 = this.d;
                hx2Var2.o0 = hashMap;
                hx2Var2.p0 = hashMap2;
                return;
        }
    }
}
