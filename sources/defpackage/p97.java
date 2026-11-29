package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
public final class p97 implements Runnable {
    public final byte a;
    public final ye7 b;
    public final r54 c;
    public final ConcurrentHashMap d;
    public final ConcurrentHashMap e;

    public p97(ye7 ye7Var, r54 r54Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = ye7Var;
        this.c = r54Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        r54 r54Var = this.c;
        ye7 ye7Var = this.b;
        switch (b) {
            case 0:
                r54Var.b(ye7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                hm.c3(new qa7(ye7Var, r54Var, (byte) 0));
                return;
            case 1:
                r54Var.b(ye7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                hm.c3(new qa7(ye7Var, r54Var, (byte) 2));
                return;
            default:
                ye7 ye7Var2 = this.b;
                nh7 messagesStorage = ye7Var2.getMessagesStorage();
                r54 r54Var2 = this.c;
                ArrayList arrayList = r54Var2.a;
                p97 p97Var = new p97(ye7Var2, r54Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.J(new bu6(messagesStorage, arrayList, p97Var, (byte) 3));
                    return;
                }
                return;
        }
    }
}
