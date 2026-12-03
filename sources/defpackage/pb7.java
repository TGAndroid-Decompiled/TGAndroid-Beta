package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
public final class pb7 implements Runnable {
    public final byte a;
    public final ah7 b;
    public final p64 c;
    public final ConcurrentHashMap d;
    public final ConcurrentHashMap e;

    public pb7(ah7 ah7Var, p64 p64Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = ah7Var;
        this.c = p64Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        p64 p64Var = this.c;
        ah7 ah7Var = this.b;
        switch (b) {
            case 0:
                p64Var.b(ah7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                pl.e3(new pd7(ah7Var, p64Var, (byte) 1));
                return;
            case 1:
                p64Var.b(ah7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                pl.e3(new pd7(ah7Var, p64Var, (byte) 2));
                return;
            default:
                ah7 ah7Var2 = this.b;
                pj7 messagesStorage = ah7Var2.getMessagesStorage();
                p64 p64Var2 = this.c;
                ArrayList arrayList = p64Var2.a;
                pb7 pb7Var = new pb7(ah7Var2, p64Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.J(new bw6(messagesStorage, arrayList, pb7Var, (byte) 3));
                    return;
                }
                return;
        }
    }
}
