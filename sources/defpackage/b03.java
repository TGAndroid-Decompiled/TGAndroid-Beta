package defpackage;

import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class b03 implements Runnable {
    public final byte a;
    public final h03 b;
    public final HashMap c;
    public final HashMap d;

    public b03(h03 h03Var, HashMap hashMap, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = h03Var;
        this.c = hashMap;
        this.d = hashMap2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                h03 h03Var = this.b;
                Utilities.e.b(new b03(h03Var, this.c, this.d, (byte) 1));
                if (!h03Var.e) {
                    h03Var.e = true;
                    qs7 messagesStorage = h03Var.getMessagesStorage();
                    messagesStorage.a.b(new rr7(messagesStorage, false, (byte) 0));
                    return;
                }
                return;
            default:
                h03 h03Var2 = this.b;
                HashMap hashMap = this.c;
                HashMap hashMap2 = this.d;
                h03Var2.o0 = hashMap;
                h03Var2.p0 = hashMap2;
                return;
        }
    }
}
