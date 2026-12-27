package defpackage;

import java.util.ArrayList;
public final class ox3 implements Runnable {
    public final byte a;
    public final qhe b;
    public final ArrayList c;

    public ox3(qhe qheVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = qheVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        qhe qheVar = this.b;
        switch (b) {
            case 0:
                qheVar.a(arrayList);
                return;
            default:
                if (qheVar != null) {
                    qheVar.a(arrayList);
                    return;
                }
                return;
        }
    }
}
