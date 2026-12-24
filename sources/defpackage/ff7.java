package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
public final class ff7 implements Runnable {
    public final byte a;
    public final pk7 b;
    public final j74 c;
    public final ConcurrentHashMap d;
    public final ConcurrentHashMap e;

    public ff7(pk7 pk7Var, j74 j74Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = pk7Var;
        this.c = j74Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        j74 j74Var = this.c;
        pk7 pk7Var = this.b;
        switch (b) {
            case 0:
                j74Var.b(pk7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                bm.g3(new hg7(pk7Var, j74Var, (byte) 0));
                return;
            case 1:
                j74Var.b(pk7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                bm.g3(new hg7(pk7Var, j74Var, (byte) 2));
                return;
            default:
                pk7 pk7Var2 = this.b;
                en7 messagesStorage = pk7Var2.getMessagesStorage();
                j74 j74Var2 = this.c;
                ArrayList arrayList = j74Var2.a;
                ff7 ff7Var = new ff7(pk7Var2, j74Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.J(new lz6(messagesStorage, arrayList, ff7Var, (byte) 3));
                    return;
                }
                return;
        }
    }
}
