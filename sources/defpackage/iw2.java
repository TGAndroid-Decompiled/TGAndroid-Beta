package defpackage;

import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class iw2 implements Runnable {
    public final byte a;
    public final pw2 b;
    public final HashMap c;
    public final HashMap d;

    public iw2(pw2 pw2Var, HashMap hashMap, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = pw2Var;
        this.c = hashMap;
        this.d = hashMap2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                pw2 pw2Var = this.b;
                Utilities.e.c(new iw2(pw2Var, this.c, this.d, (byte) 1));
                if (!pw2Var.e) {
                    pw2Var.e = true;
                    vi7 messagesStorage = pw2Var.getMessagesStorage();
                    messagesStorage.a.c(new vh7(messagesStorage, false, (byte) 0));
                    return;
                }
                return;
            default:
                pw2 pw2Var2 = this.b;
                HashMap hashMap = this.c;
                HashMap hashMap2 = this.d;
                pw2Var2.l0 = hashMap;
                pw2Var2.m0 = hashMap2;
                return;
        }
    }
}
