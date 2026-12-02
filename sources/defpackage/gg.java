package defpackage;

import java.util.HashMap;
public final class gg implements Runnable {
    public final byte a;
    public final qic b;
    public final HashMap c;

    public gg(qic qicVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = qicVar;
        this.c = hashMap;
    }

    @Override
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        qic qicVar = this.b;
        switch (b) {
            case 0:
                qicVar.a(hashMap);
                return;
            default:
                qicVar.a(hashMap);
                return;
        }
    }
}
