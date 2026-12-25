package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
public final class qk7 implements Runnable {
    public final byte a;
    public final cq7 b;
    public final mb4 c;
    public final ConcurrentHashMap d;
    public final ConcurrentHashMap e;

    public qk7(cq7 cq7Var, mb4 mb4Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = cq7Var;
        this.c = mb4Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        mb4 mb4Var = this.c;
        cq7 cq7Var = this.b;
        switch (b) {
            case 0:
                mb4Var.b(cq7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                cn.g3(new ql7(cq7Var, mb4Var, (byte) 0));
                return;
            case 1:
                mb4Var.b(cq7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                cn.g3(new ql7(cq7Var, mb4Var, (byte) 2));
                return;
            default:
                cq7 cq7Var2 = this.b;
                qs7 messagesStorage = cq7Var2.getMessagesStorage();
                mb4 mb4Var2 = this.c;
                ArrayList arrayList = mb4Var2.a;
                qk7 qk7Var = new qk7(cq7Var2, mb4Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.J(new z47(messagesStorage, arrayList, qk7Var, (byte) 3));
                    return;
                }
                return;
        }
    }
}
