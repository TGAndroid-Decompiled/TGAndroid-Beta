package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
public final class ic7 implements Runnable {
    public final byte a;
    public final qh7 b;
    public final s64 c;
    public final ConcurrentHashMap d;
    public final ConcurrentHashMap e;

    public ic7(qh7 qh7Var, s64 s64Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = qh7Var;
        this.c = s64Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        s64 s64Var = this.c;
        qh7 qh7Var = this.b;
        switch (b) {
            case 0:
                s64Var.b(qh7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                ul.e3(new sd7(qh7Var, s64Var, (byte) 0));
                return;
            case 1:
                s64Var.b(qh7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                ul.e3(new sd7(qh7Var, s64Var, (byte) 2));
                return;
            default:
                qh7 qh7Var2 = this.b;
                gk7 messagesStorage = qh7Var2.getMessagesStorage();
                s64 s64Var2 = this.c;
                ArrayList arrayList = s64Var2.a;
                ic7 ic7Var = new ic7(qh7Var2, s64Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.J(new rw6(messagesStorage, arrayList, ic7Var, (byte) 3));
                    return;
                }
                return;
        }
    }
}
