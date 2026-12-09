package defpackage;

import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class lx2 implements Runnable {
    public final byte a;
    public final sx2 b;
    public final HashMap c;
    public final HashMap d;

    public lx2(sx2 sx2Var, HashMap hashMap, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = sx2Var;
        this.c = hashMap;
        this.d = hashMap2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                sx2 sx2Var = this.b;
                Utilities.e.b(new lx2(sx2Var, this.c, this.d, (byte) 1));
                if (!sx2Var.e) {
                    sx2Var.e = true;
                    ml7 messagesStorage = sx2Var.getMessagesStorage();
                    messagesStorage.a.b(new lk7(messagesStorage, false, (byte) 0));
                    return;
                }
                return;
            default:
                sx2 sx2Var2 = this.b;
                HashMap hashMap = this.c;
                HashMap hashMap2 = this.d;
                sx2Var2.l0 = hashMap;
                sx2Var2.m0 = hashMap2;
                return;
        }
    }
}
