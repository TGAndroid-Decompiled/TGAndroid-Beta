package defpackage;

import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class cx2 implements Runnable {
    public final byte a;
    public final jx2 b;
    public final HashMap c;
    public final HashMap d;

    public cx2(jx2 jx2Var, HashMap hashMap, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = jx2Var;
        this.c = hashMap;
        this.d = hashMap2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                jx2 jx2Var = this.b;
                Utilities.e.b(new cx2(jx2Var, this.c, this.d, (byte) 1));
                if (!jx2Var.e) {
                    jx2Var.e = true;
                    pj7 messagesStorage = jx2Var.getMessagesStorage();
                    messagesStorage.a.b(new pi7(messagesStorage, false, (byte) 0));
                    return;
                }
                return;
            default:
                jx2 jx2Var2 = this.b;
                HashMap hashMap = this.c;
                HashMap hashMap2 = this.d;
                jx2Var2.l0 = hashMap;
                jx2Var2.m0 = hashMap2;
                return;
        }
    }
}
