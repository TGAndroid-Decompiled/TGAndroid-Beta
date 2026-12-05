package defpackage;

import java.util.HashMap;
public final class hg implements Runnable {
    public final byte a;
    public final fkc b;
    public final HashMap c;

    public hg(fkc fkcVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = fkcVar;
        this.c = hashMap;
    }

    @Override
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        fkc fkcVar = this.b;
        switch (b) {
            case 0:
                fkcVar.a(hashMap);
                return;
            default:
                fkcVar.a(hashMap);
                return;
        }
    }
}
