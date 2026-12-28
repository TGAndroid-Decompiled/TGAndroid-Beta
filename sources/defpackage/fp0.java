package defpackage;

import java.util.ArrayList;
public final class fp0 implements Runnable {
    public final byte a;
    public final tub b;
    public final int c;
    public final ArrayList d;
    public final d8f e;

    public fp0(tub tubVar, int i, ArrayList arrayList, d8f d8fVar, byte b) {
        this.a = b;
        this.b = tubVar;
        this.c = i;
        this.d = arrayList;
        this.e = d8fVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d8f d8fVar = this.e;
        ArrayList arrayList = this.d;
        int i = this.c;
        tub tubVar = this.b;
        switch (b) {
            case 0:
                if (tubVar == null) {
                    mp0.o(i, arrayList);
                }
                d8fVar.a(arrayList);
                return;
            default:
                if (tubVar == null) {
                    mp0.o(i, arrayList);
                }
                d8fVar.a(arrayList);
                return;
        }
    }
}
