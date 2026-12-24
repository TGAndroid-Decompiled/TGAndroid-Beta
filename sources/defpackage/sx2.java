package defpackage;

import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class sx2 implements Runnable {
    public final byte a;
    public final yx2 b;
    public final HashMap c;
    public final HashMap d;

    public sx2(yx2 yx2Var, HashMap hashMap, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = yx2Var;
        this.c = hashMap;
        this.d = hashMap2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                yx2 yx2Var = this.b;
                Utilities.e.b(new sx2(yx2Var, this.c, this.d, (byte) 1));
                if (!yx2Var.e) {
                    yx2Var.e = true;
                    en7 messagesStorage = yx2Var.getMessagesStorage();
                    messagesStorage.a.b(new em7(messagesStorage, false, (byte) 0));
                    return;
                }
                return;
            default:
                yx2 yx2Var2 = this.b;
                HashMap hashMap = this.c;
                HashMap hashMap2 = this.d;
                yx2Var2.l0 = hashMap;
                yx2Var2.m0 = hashMap2;
                return;
        }
    }
}
