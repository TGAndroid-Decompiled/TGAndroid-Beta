package defpackage;

import java.util.ArrayList;
public final class sc4 implements Runnable {
    public final byte a;
    public final jf b;

    public sc4(jf jfVar, byte b) {
        this.a = b;
        this.b = jfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jf jfVar = this.b;
        switch (b) {
            case 0:
                ((ad4) jfVar.c).a(jfVar.b, -4, (ArrayList) jfVar.d);
                return;
            case 1:
                ((ad4) jfVar.c).a(jfVar.b, -3, (ArrayList) jfVar.d);
                return;
            default:
                ((ad4) jfVar.c).a(jfVar.b, -4, (ArrayList) jfVar.d);
                return;
        }
    }
}
