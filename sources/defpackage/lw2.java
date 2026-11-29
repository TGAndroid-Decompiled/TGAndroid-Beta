package defpackage;

import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class lw2 implements Runnable {
    public final byte a;
    public final rw2 b;
    public final HashMap c;
    public final HashMap d;

    public lw2(rw2 rw2Var, HashMap hashMap, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = rw2Var;
        this.c = hashMap;
        this.d = hashMap2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                rw2 rw2Var = this.b;
                Utilities.e.c(new lw2(rw2Var, this.c, this.d, (byte) 1));
                if (!rw2Var.e) {
                    rw2Var.e = true;
                    nh7 messagesStorage = rw2Var.getMessagesStorage();
                    messagesStorage.a.c(new ng7(messagesStorage, false, (byte) 0));
                    return;
                }
                return;
            default:
                rw2 rw2Var2 = this.b;
                HashMap hashMap = this.c;
                HashMap hashMap2 = this.d;
                rw2Var2.l0 = hashMap;
                rw2Var2.m0 = hashMap2;
                return;
        }
    }
}
