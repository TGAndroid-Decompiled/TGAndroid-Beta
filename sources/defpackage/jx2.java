package defpackage;

import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class jx2 implements Runnable {
    public final byte a;
    public final px2 b;
    public final HashMap c;
    public final HashMap d;

    public jx2(px2 px2Var, HashMap hashMap, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = px2Var;
        this.c = hashMap;
        this.d = hashMap2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                px2 px2Var = this.b;
                Utilities.e.b(new jx2(px2Var, this.c, this.d, (byte) 1));
                if (!px2Var.e) {
                    px2Var.e = true;
                    zk7 messagesStorage = px2Var.getMessagesStorage();
                    messagesStorage.a.b(new yj7(messagesStorage, false, (byte) 0));
                    return;
                }
                return;
            default:
                px2 px2Var2 = this.b;
                HashMap hashMap = this.c;
                HashMap hashMap2 = this.d;
                px2Var2.l0 = hashMap;
                px2Var2.m0 = hashMap2;
                return;
        }
    }
}
