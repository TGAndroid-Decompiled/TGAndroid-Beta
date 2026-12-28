package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
public final class rd7 implements Runnable {
    public final byte a;
    public final gj7 b;
    public final s74 c;
    public final ConcurrentHashMap d;
    public final ConcurrentHashMap e;

    public rd7(gj7 gj7Var, s74 s74Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = gj7Var;
        this.c = s74Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        s74 s74Var = this.c;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                s74Var.b(gj7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                nm.h3(new ue7(gj7Var, s74Var, (byte) 0));
                return;
            case 1:
                s74Var.b(gj7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                nm.h3(new ue7(gj7Var, s74Var, (byte) 2));
                return;
            default:
                gj7 gj7Var2 = this.b;
                xl7 messagesStorage = gj7Var2.getMessagesStorage();
                s74 s74Var2 = this.c;
                ArrayList arrayList = s74Var2.a;
                rd7 rd7Var = new rd7(gj7Var2, s74Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.K(new jy6(messagesStorage, arrayList, rd7Var, (byte) 3));
                    return;
                }
                return;
        }
    }
}
