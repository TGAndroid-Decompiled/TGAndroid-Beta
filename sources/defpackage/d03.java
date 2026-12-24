package defpackage;

import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class d03 implements Runnable {
    public final byte a;
    public final j03 b;
    public final HashMap c;
    public final HashMap d;

    public d03(j03 j03Var, HashMap hashMap, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = j03Var;
        this.c = hashMap;
        this.d = hashMap2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                j03 j03Var = this.b;
                Utilities.e.b(new d03(j03Var, this.c, this.d, (byte) 1));
                if (!j03Var.e) {
                    j03Var.e = true;
                    et7 messagesStorage = j03Var.getMessagesStorage();
                    messagesStorage.a.b(new fs7(messagesStorage, false, (byte) 0));
                    return;
                }
                return;
            default:
                j03 j03Var2 = this.b;
                HashMap hashMap = this.c;
                HashMap hashMap2 = this.d;
                j03Var2.o0 = hashMap;
                j03Var2.p0 = hashMap2;
                return;
        }
    }
}
