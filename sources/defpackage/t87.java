package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
public final class t87 implements Runnable {
    public final byte a;
    public final ce7 b;
    public final v44 c;
    public final ConcurrentHashMap d;
    public final ConcurrentHashMap e;

    public t87(ce7 ce7Var, v44 v44Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = ce7Var;
        this.c = v44Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        v44 v44Var = this.c;
        ce7 ce7Var = this.b;
        switch (b) {
            case 0:
                v44Var.b(ce7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                gl.d3(new u97(ce7Var, v44Var, (byte) 0));
                return;
            case 1:
                v44Var.b(ce7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                gl.d3(new u97(ce7Var, v44Var, (byte) 2));
                return;
            default:
                ce7 ce7Var2 = this.b;
                rg7 messagesStorage = ce7Var2.getMessagesStorage();
                v44 v44Var2 = this.c;
                ArrayList arrayList = v44Var2.a;
                t87 t87Var = new t87(ce7Var2, v44Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.J(new ht6(messagesStorage, arrayList, t87Var, (byte) 3));
                    return;
                }
                return;
        }
    }
}
