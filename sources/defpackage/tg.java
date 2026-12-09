package defpackage;

import java.util.HashMap;
public final class tg implements Runnable {
    public final byte a;
    public final glc b;
    public final HashMap c;

    public tg(glc glcVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = glcVar;
        this.c = hashMap;
    }

    @Override
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        glc glcVar = this.b;
        switch (b) {
            case 0:
                glcVar.a(hashMap);
                return;
            default:
                glcVar.a(hashMap);
                return;
        }
    }
}
