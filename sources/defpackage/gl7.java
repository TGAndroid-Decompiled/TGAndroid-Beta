package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
public final class gl7 implements Runnable {
    public final byte a;
    public final pq7 b;
    public final ob4 c;
    public final ConcurrentHashMap d;
    public final ConcurrentHashMap e;

    public gl7(pq7 pq7Var, ob4 ob4Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = pq7Var;
        this.c = ob4Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        ob4 ob4Var = this.c;
        pq7 pq7Var = this.b;
        switch (b) {
            case 0:
                ob4Var.b(pq7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                cn.g3(new hm7(pq7Var, ob4Var, (byte) 0));
                return;
            case 1:
                ob4Var.b(pq7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                cn.g3(new hm7(pq7Var, ob4Var, (byte) 2));
                return;
            default:
                pq7 pq7Var2 = this.b;
                et7 messagesStorage = pq7Var2.getMessagesStorage();
                ob4 ob4Var2 = this.c;
                ArrayList arrayList = ob4Var2.a;
                gl7 gl7Var = new gl7(pq7Var2, ob4Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.J(new o57(messagesStorage, arrayList, gl7Var, (byte) 3));
                    return;
                }
                return;
        }
    }
}
