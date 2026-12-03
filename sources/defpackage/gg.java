package defpackage;

import java.util.HashMap;
public final class gg implements Runnable {
    public final byte a;
    public final pic b;
    public final HashMap c;

    public gg(pic picVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = picVar;
        this.c = hashMap;
    }

    @Override
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        pic picVar = this.b;
        switch (b) {
            case 0:
                picVar.a(hashMap);
                return;
            default:
                picVar.a(hashMap);
                return;
        }
    }
}
