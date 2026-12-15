package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
public final class be7 implements Runnable {
    public final byte a;
    public final lj7 b;
    public final l74 c;
    public final ConcurrentHashMap d;
    public final ConcurrentHashMap e;

    public be7(lj7 lj7Var, l74 l74Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = lj7Var;
        this.c = l74Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        l74 l74Var = this.c;
        lj7 lj7Var = this.b;
        switch (b) {
            case 0:
                l74Var.b(lj7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                bm.f3(new lf7(lj7Var, l74Var, (byte) 0));
                return;
            case 1:
                l74Var.b(lj7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                bm.f3(new lf7(lj7Var, l74Var, (byte) 2));
                return;
            default:
                lj7 lj7Var2 = this.b;
                zl7 messagesStorage = lj7Var2.getMessagesStorage();
                l74 l74Var2 = this.c;
                ArrayList arrayList = l74Var2.a;
                be7 be7Var = new be7(lj7Var2, l74Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.J(new iy6(messagesStorage, arrayList, be7Var, (byte) 3));
                    return;
                }
                return;
        }
    }
}
