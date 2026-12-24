package defpackage;

import java.util.ArrayList;
public final class au3 implements Runnable {
    public final byte a;
    public final cqc b;
    public final ArrayList c;

    public au3(cqc cqcVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = cqcVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        cqc cqcVar = this.b;
        switch (b) {
            case 0:
                cqcVar.a(arrayList);
                return;
            default:
                if (cqcVar != null) {
                    cqcVar.a(arrayList);
                    return;
                }
                return;
        }
    }
}
