package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
public final class uj7 implements Runnable {
    public final byte a;
    public final ep7 b;
    public final ha4 c;
    public final ConcurrentHashMap d;
    public final ConcurrentHashMap e;

    public uj7(ep7 ep7Var, ha4 ha4Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = ep7Var;
        this.c = ha4Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        ha4 ha4Var = this.c;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                ha4Var.b(ep7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                cm.f3(new dl7(ep7Var, ha4Var, (byte) 0));
                return;
            case 1:
                ha4Var.b(ep7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                cm.f3(new dl7(ep7Var, ha4Var, (byte) 2));
                return;
            default:
                ep7 ep7Var2 = this.b;
                sr7 messagesStorage = ep7Var2.getMessagesStorage();
                ha4 ha4Var2 = this.c;
                ArrayList arrayList = ha4Var2.a;
                uj7 uj7Var = new uj7(ep7Var2, ha4Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.J(new e47(messagesStorage, arrayList, uj7Var, (byte) 3));
                    return;
                }
                return;
        }
    }
}
