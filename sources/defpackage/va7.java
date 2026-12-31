package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
public final class va7 implements Runnable {
    public final byte a;
    public final gg7 b;
    public final t54 c;
    public final ConcurrentHashMap d;
    public final ConcurrentHashMap e;

    public va7(gg7 gg7Var, t54 t54Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.c = t54Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        t54 t54Var = this.c;
        gg7 gg7Var = this.b;
        switch (b) {
            case 0:
                t54Var.P(gg7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                pm.h3(new bc7(gg7Var, t54Var, (byte) 0));
                return;
            case 1:
                t54Var.P(gg7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                pm.h3(new bc7(gg7Var, t54Var, (byte) 2));
                return;
            default:
                gg7 gg7Var2 = this.b;
                wi7 messagesStorage = gg7Var2.getMessagesStorage();
                t54 t54Var2 = this.c;
                ArrayList arrayList = (ArrayList) t54Var2.b;
                va7 va7Var = new va7(gg7Var2, t54Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.L(new ft6(messagesStorage, arrayList, va7Var, (byte) 3));
                    return;
                }
                return;
        }
    }
}
