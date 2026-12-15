package defpackage;

import java.util.ArrayList;
public final class ut3 implements Runnable {
    public final byte a;
    public final qmc b;
    public final ArrayList c;

    public ut3(qmc qmcVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = qmcVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        qmc qmcVar = this.b;
        switch (b) {
            case 0:
                qmcVar.a(arrayList);
                return;
            default:
                if (qmcVar != null) {
                    qmcVar.a(arrayList);
                    return;
                }
                return;
        }
    }
}
