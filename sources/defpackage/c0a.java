package defpackage;

import java.util.ArrayList;
public final class c0a implements Runnable {
    public final byte a;
    public final e0a b;

    public c0a(e0a e0aVar, byte b) {
        this.a = b;
        this.b = e0aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e0a e0aVar = this.b;
        switch (b) {
            case 0:
                e0aVar.o = false;
                e0aVar.l = false;
                return;
            case 1:
                e0aVar.o = false;
                return;
            case 2:
                e0aVar.k();
                return;
            case 3:
                e0aVar.g(false);
                return;
            default:
                if (!e0aVar.o) {
                    e0aVar.o = true;
                    ArrayList arrayList = new ArrayList(e0aVar.j);
                    ak7 a0 = ak7.a0(e0aVar.a);
                    a0.a.b(new ts9(e0aVar, a0, arrayList, (byte) 8));
                    return;
                }
                return;
        }
    }
}
