package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
public final class nd7 implements Runnable {
    public final byte a;
    public final xi7 b;
    public final w64 c;
    public final ConcurrentHashMap d;
    public final ConcurrentHashMap e;

    public nd7(xi7 xi7Var, w64 w64Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = xi7Var;
        this.c = w64Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        w64 w64Var = this.c;
        xi7 xi7Var = this.b;
        switch (b) {
            case 0:
                w64Var.b(xi7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                bm.f3(new xe7(xi7Var, w64Var, (byte) 0));
                return;
            case 1:
                w64Var.b(xi7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                bm.f3(new xe7(xi7Var, w64Var, (byte) 2));
                return;
            default:
                xi7 xi7Var2 = this.b;
                ml7 messagesStorage = xi7Var2.getMessagesStorage();
                w64 w64Var2 = this.c;
                ArrayList arrayList = w64Var2.a;
                nd7 nd7Var = new nd7(xi7Var2, w64Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.J(new wx6(messagesStorage, arrayList, nd7Var, (byte) 3));
                    return;
                }
                return;
        }
    }
}
