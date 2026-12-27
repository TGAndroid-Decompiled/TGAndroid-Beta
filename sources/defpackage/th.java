package defpackage;

import java.util.HashMap;
public final class th implements Runnable {
    public final byte a;
    public final qhe b;
    public final HashMap c;

    public th(qhe qheVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = qheVar;
        this.c = hashMap;
    }

    @Override
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        qhe qheVar = this.b;
        switch (b) {
            case 0:
                qheVar.a(hashMap);
                return;
            default:
                qheVar.a(hashMap);
                return;
        }
    }
}
