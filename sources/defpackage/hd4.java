package defpackage;

import java.util.ArrayList;
public final class hd4 implements Runnable {
    public final byte a;
    public final qf b;

    public hd4(qf qfVar, byte b) {
        this.a = b;
        this.b = qfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qf qfVar = this.b;
        switch (b) {
            case 0:
                ((pd4) qfVar.c).a(qfVar.b, -4, (ArrayList) qfVar.d);
                return;
            case 1:
                ((pd4) qfVar.c).a(qfVar.b, -3, (ArrayList) qfVar.d);
                return;
            default:
                ((pd4) qfVar.c).a(qfVar.b, -4, (ArrayList) qfVar.d);
                return;
        }
    }
}
