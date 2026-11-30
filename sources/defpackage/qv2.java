package defpackage;

import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class qv2 implements Runnable {
    public final byte a;
    public final wv2 b;
    public final HashMap c;
    public final HashMap d;

    public qv2(wv2 wv2Var, HashMap hashMap, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = wv2Var;
        this.c = hashMap;
        this.d = hashMap2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                wv2 wv2Var = this.b;
                Utilities.e.c(new qv2(wv2Var, this.c, this.d, (byte) 1));
                if (!wv2Var.e) {
                    wv2Var.e = true;
                    uh7 messagesStorage = wv2Var.getMessagesStorage();
                    messagesStorage.a.c(new ug7(messagesStorage, false, (byte) 0));
                    return;
                }
                return;
            default:
                wv2 wv2Var2 = this.b;
                HashMap hashMap = this.c;
                HashMap hashMap2 = this.d;
                wv2Var2.l0 = hashMap;
                wv2Var2.m0 = hashMap2;
                return;
        }
    }
}
