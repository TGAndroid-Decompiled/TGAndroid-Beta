package defpackage;

import java.util.ArrayList;
public final class oba implements Runnable {
    public final byte a;
    public final qba b;

    public oba(qba qbaVar, byte b) {
        this.a = b;
        this.b = qbaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qba qbaVar = this.b;
        switch (b) {
            case 0:
                qbaVar.o = false;
                qbaVar.l = false;
                return;
            case 1:
                qbaVar.o = false;
                return;
            case 2:
                qbaVar.k();
                return;
            case 3:
                qbaVar.g(false);
                return;
            default:
                if (!qbaVar.o) {
                    qbaVar.o = true;
                    ArrayList arrayList = new ArrayList(qbaVar.j);
                    et7 a0 = et7.a0(qbaVar.a);
                    a0.a.b(new dd9(qbaVar, a0, arrayList, (byte) 19));
                    return;
                }
                return;
        }
    }
}
