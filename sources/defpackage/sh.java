package defpackage;

import java.util.HashMap;
public final class sh implements Runnable {
    public final byte a;
    public final yjf b;
    public final HashMap c;

    public sh(yjf yjfVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = yjfVar;
        this.c = hashMap;
    }

    @Override
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        yjf yjfVar = this.b;
        switch (b) {
            case 0:
                yjfVar.a(hashMap);
                return;
            default:
                yjfVar.a(hashMap);
                return;
        }
    }
}
