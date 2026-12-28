package defpackage;

import java.util.HashMap;
public final class qh implements Runnable {
    public final byte a;
    public final d8f b;
    public final HashMap c;

    public qh(d8f d8fVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = d8fVar;
        this.c = hashMap;
    }

    @Override
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        d8f d8fVar = this.b;
        switch (b) {
            case 0:
                d8fVar.a(hashMap);
                return;
            default:
                d8fVar.a(hashMap);
                return;
        }
    }
}
