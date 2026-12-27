package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
public final class uk7 implements Runnable {
    public final byte a;
    public final kq7 b;
    public final ib4 c;
    public final ConcurrentHashMap d;
    public final ConcurrentHashMap e;

    public uk7(kq7 kq7Var, ib4 ib4Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = kq7Var;
        this.c = ib4Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        ib4 ib4Var = this.c;
        kq7 kq7Var = this.b;
        switch (b) {
            case 0:
                ib4Var.b(kq7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                an.h3(new yl7(kq7Var, ib4Var, (byte) 0));
                return;
            case 1:
                ib4Var.b(kq7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                an.h3(new yl7(kq7Var, ib4Var, (byte) 2));
                return;
            default:
                kq7 kq7Var2 = this.b;
                at7 messagesStorage = kq7Var2.getMessagesStorage();
                ib4 ib4Var2 = this.c;
                ArrayList arrayList = ib4Var2.a;
                uk7 uk7Var = new uk7(kq7Var2, ib4Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.K(new h57(messagesStorage, arrayList, uk7Var, (byte) 3));
                    return;
                }
                return;
        }
    }
}
