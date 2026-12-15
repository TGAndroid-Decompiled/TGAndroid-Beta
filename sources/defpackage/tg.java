package defpackage;

import java.util.HashMap;
public final class tg implements Runnable {
    public final byte a;
    public final zmc b;
    public final HashMap c;

    public tg(zmc zmcVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = zmcVar;
        this.c = hashMap;
    }

    @Override
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        zmc zmcVar = this.b;
        switch (b) {
            case 0:
                zmcVar.a(hashMap);
                return;
            default:
                zmcVar.a(hashMap);
                return;
        }
    }
}
