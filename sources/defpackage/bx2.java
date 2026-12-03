package defpackage;

import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class bx2 implements Runnable {
    public final byte a;
    public final ix2 b;
    public final HashMap c;
    public final HashMap d;

    public bx2(ix2 ix2Var, HashMap hashMap, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = ix2Var;
        this.c = hashMap;
        this.d = hashMap2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ix2 ix2Var = this.b;
                Utilities.e.c(new bx2(ix2Var, this.c, this.d, (byte) 1));
                if (!ix2Var.e) {
                    ix2Var.e = true;
                    oj7 messagesStorage = ix2Var.getMessagesStorage();
                    messagesStorage.a.c(new oi7(messagesStorage, false, (byte) 0));
                    return;
                }
                return;
            default:
                ix2 ix2Var2 = this.b;
                HashMap hashMap = this.c;
                HashMap hashMap2 = this.d;
                ix2Var2.l0 = hashMap;
                ix2Var2.m0 = hashMap2;
                return;
        }
    }
}
