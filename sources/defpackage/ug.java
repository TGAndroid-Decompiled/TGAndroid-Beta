package defpackage;

import java.util.HashMap;
public final class ug implements Runnable {
    public final byte a;
    public final yvc b;
    public final HashMap c;

    public ug(yvc yvcVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = yvcVar;
        this.c = hashMap;
    }

    @Override
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        yvc yvcVar = this.b;
        switch (b) {
            case 0:
                yvcVar.a(hashMap);
                return;
            default:
                yvcVar.a(hashMap);
                return;
        }
    }
}
