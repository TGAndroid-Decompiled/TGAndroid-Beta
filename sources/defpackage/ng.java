package defpackage;

import java.util.HashMap;
public final class ng implements Runnable {
    public final byte a;
    public final mkc b;
    public final HashMap c;

    public ng(mkc mkcVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = mkcVar;
        this.c = hashMap;
    }

    @Override
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        mkc mkcVar = this.b;
        switch (b) {
            case 0:
                mkcVar.a(hashMap);
                return;
            default:
                mkcVar.a(hashMap);
                return;
        }
    }
}
