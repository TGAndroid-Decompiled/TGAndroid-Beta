package defpackage;

import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class gx2 implements Runnable {
    public final byte a;
    public final nx2 b;
    public final HashMap c;
    public final HashMap d;

    public gx2(nx2 nx2Var, HashMap hashMap, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = nx2Var;
        this.c = hashMap;
        this.d = hashMap2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                nx2 nx2Var = this.b;
                Utilities.e.b(new gx2(nx2Var, this.c, this.d, (byte) 1));
                if (!nx2Var.e) {
                    nx2Var.e = true;
                    gk7 messagesStorage = nx2Var.getMessagesStorage();
                    messagesStorage.a.b(new fj7(messagesStorage, false, (byte) 0));
                    return;
                }
                return;
            default:
                nx2 nx2Var2 = this.b;
                HashMap hashMap = this.c;
                HashMap hashMap2 = this.d;
                nx2Var2.l0 = hashMap;
                nx2Var2.m0 = hashMap2;
                return;
        }
    }
}
