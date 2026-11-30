package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
public final class v97 implements Runnable {
    public final byte a;
    public final ef7 b;
    public final y44 c;
    public final ConcurrentHashMap d;
    public final ConcurrentHashMap e;

    public v97(ef7 ef7Var, y44 y44Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = ef7Var;
        this.c = y44Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        y44 y44Var = this.c;
        ef7 ef7Var = this.b;
        switch (b) {
            case 0:
                y44Var.b(ef7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                hl.d3(new wa7(ef7Var, y44Var, (byte) 0));
                return;
            case 1:
                y44Var.b(ef7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                hl.d3(new wa7(ef7Var, y44Var, (byte) 2));
                return;
            default:
                ef7 ef7Var2 = this.b;
                uh7 messagesStorage = ef7Var2.getMessagesStorage();
                y44 y44Var2 = this.c;
                ArrayList arrayList = y44Var2.a;
                v97 v97Var = new v97(ef7Var2, y44Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.J(new ju6(messagesStorage, arrayList, v97Var, (byte) 3));
                    return;
                }
                return;
        }
    }
}
