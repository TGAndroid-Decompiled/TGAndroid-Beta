package defpackage;

import java.util.HashMap;
public final class tg implements Runnable {
    public final byte a;
    public final cnc b;
    public final HashMap c;

    public tg(cnc cncVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = cncVar;
        this.c = hashMap;
    }

    @Override
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        cnc cncVar = this.b;
        switch (b) {
            case 0:
                cncVar.a(hashMap);
                return;
            default:
                cncVar.a(hashMap);
                return;
        }
    }
}
