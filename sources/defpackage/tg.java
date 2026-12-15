package defpackage;

import java.util.HashMap;
public final class tg implements Runnable {
    public final byte a;
    public final xmc b;
    public final HashMap c;

    public tg(xmc xmcVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = xmcVar;
        this.c = hashMap;
    }

    @Override
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        xmc xmcVar = this.b;
        switch (b) {
            case 0:
                xmcVar.a(hashMap);
                return;
            default:
                xmcVar.a(hashMap);
                return;
        }
    }
}
