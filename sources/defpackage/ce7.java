package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
public final class ce7 implements Runnable {
    public final byte a;
    public final mj7 b;
    public final m74 c;
    public final ConcurrentHashMap d;
    public final ConcurrentHashMap e;

    public ce7(mj7 mj7Var, m74 m74Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = mj7Var;
        this.c = m74Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        m74 m74Var = this.c;
        mj7 mj7Var = this.b;
        switch (b) {
            case 0:
                m74Var.b(mj7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                bm.f3(new mf7(mj7Var, m74Var, (byte) 0));
                return;
            case 1:
                m74Var.b(mj7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                bm.f3(new mf7(mj7Var, m74Var, (byte) 2));
                return;
            default:
                mj7 mj7Var2 = this.b;
                am7 messagesStorage = mj7Var2.getMessagesStorage();
                m74 m74Var2 = this.c;
                ArrayList arrayList = m74Var2.a;
                ce7 ce7Var = new ce7(mj7Var2, m74Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.J(new jy6(messagesStorage, arrayList, ce7Var, (byte) 3));
                    return;
                }
                return;
        }
    }
}
