package defpackage;

import java.util.ArrayList;
public final class l2a implements Runnable {
    public final byte a;
    public final n2a b;

    public l2a(n2a n2aVar, byte b) {
        this.a = b;
        this.b = n2aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n2a n2aVar = this.b;
        switch (b) {
            case 0:
                n2aVar.o = false;
                n2aVar.l = false;
                return;
            case 1:
                n2aVar.o = false;
                return;
            case 2:
                n2aVar.k();
                return;
            case 3:
                n2aVar.g(false);
                return;
            default:
                if (!n2aVar.o) {
                    n2aVar.o = true;
                    ArrayList arrayList = new ArrayList(n2aVar.j);
                    cm7 a0 = cm7.a0(n2aVar.a);
                    a0.a.b(new hq9(n2aVar, a0, arrayList, (byte) 11));
                    return;
                }
                return;
        }
    }
}
