package defpackage;

import java.util.ArrayList;
public final class n0a implements Runnable {
    public final byte a;
    public final p0a b;

    public n0a(p0a p0aVar, byte b) {
        this.a = b;
        this.b = p0aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p0a p0aVar = this.b;
        switch (b) {
            case 0:
                p0aVar.o = false;
                p0aVar.l = false;
                return;
            case 1:
                p0aVar.o = false;
                return;
            case 2:
                p0aVar.k();
                return;
            case 3:
                p0aVar.g(false);
                return;
            default:
                if (!p0aVar.o) {
                    p0aVar.o = true;
                    ArrayList arrayList = new ArrayList(p0aVar.j);
                    gk7 a0 = gk7.a0(p0aVar.a);
                    a0.a.b(new et9(p0aVar, a0, arrayList, (byte) 8));
                    return;
                }
                return;
        }
    }
}
