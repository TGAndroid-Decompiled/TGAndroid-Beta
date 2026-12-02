package defpackage;

import java.util.ArrayList;
public final class tc4 implements Runnable {
    public final byte a;
    public final jf b;

    public tc4(jf jfVar, byte b) {
        this.a = b;
        this.b = jfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jf jfVar = this.b;
        switch (b) {
            case 0:
                ((bd4) jfVar.c).a(jfVar.b, -4, (ArrayList) jfVar.d);
                return;
            case 1:
                ((bd4) jfVar.c).a(jfVar.b, -3, (ArrayList) jfVar.d);
                return;
            default:
                ((bd4) jfVar.c).a(jfVar.b, -4, (ArrayList) jfVar.d);
                return;
        }
    }
}
