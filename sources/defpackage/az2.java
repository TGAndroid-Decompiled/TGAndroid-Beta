package defpackage;

import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class az2 implements Runnable {
    public final byte a;
    public final gz2 b;
    public final HashMap c;
    public final HashMap d;

    public az2(gz2 gz2Var, HashMap hashMap, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = gz2Var;
        this.c = hashMap;
        this.d = hashMap2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                gz2 gz2Var = this.b;
                Utilities.e.b(new az2(gz2Var, this.c, this.d, (byte) 1));
                if (!gz2Var.e) {
                    gz2Var.e = true;
                    sr7 messagesStorage = gz2Var.getMessagesStorage();
                    messagesStorage.a.b(new tq7(messagesStorage, false, (byte) 0));
                    return;
                }
                return;
            default:
                gz2 gz2Var2 = this.b;
                HashMap hashMap = this.c;
                HashMap hashMap2 = this.d;
                gz2Var2.o0 = hashMap;
                gz2Var2.p0 = hashMap2;
                return;
        }
    }
}
