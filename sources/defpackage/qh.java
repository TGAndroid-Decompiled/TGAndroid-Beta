package defpackage;

import java.util.HashMap;
public final class qh implements Runnable {
    public final byte a;
    public final ubf b;
    public final HashMap c;

    public qh(ubf ubfVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = ubfVar;
        this.c = hashMap;
    }

    @Override
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        ubf ubfVar = this.b;
        switch (b) {
            case 0:
                ubfVar.a(hashMap);
                return;
            default:
                ubfVar.a(hashMap);
                return;
        }
    }
}
