package defpackage;

import java.util.HashMap;
public final class tg implements Runnable {
    public final byte a;
    public final qmc b;
    public final HashMap c;

    public tg(qmc qmcVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = qmcVar;
        this.c = hashMap;
    }

    @Override
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        qmc qmcVar = this.b;
        switch (b) {
            case 0:
                qmcVar.a(hashMap);
                return;
            default:
                qmcVar.a(hashMap);
                return;
        }
    }
}
