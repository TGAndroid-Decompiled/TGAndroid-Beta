package defpackage;

import java.util.HashMap;
public final class tg implements Runnable {
    public final byte a;
    public final cqc b;
    public final HashMap c;

    public tg(cqc cqcVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = cqcVar;
        this.c = hashMap;
    }

    @Override
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        cqc cqcVar = this.b;
        switch (b) {
            case 0:
                cqcVar.a(hashMap);
                return;
            default:
                cqcVar.a(hashMap);
                return;
        }
    }
}
