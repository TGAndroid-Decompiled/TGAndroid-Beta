package defpackage;

import java.util.ArrayList;
public final class mu3 implements Runnable {
    public final byte a;
    public final d8f b;
    public final ArrayList c;

    public mu3(d8f d8fVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = d8fVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        d8f d8fVar = this.b;
        switch (b) {
            case 0:
                d8fVar.a(arrayList);
                return;
            default:
                if (d8fVar != null) {
                    d8fVar.a(arrayList);
                    return;
                }
                return;
        }
    }
}
