package defpackage;

import java.util.ArrayList;
public final class f2a implements Runnable {
    public final byte a;
    public final h2a b;

    public f2a(h2a h2aVar, byte b) {
        this.a = b;
        this.b = h2aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h2a h2aVar = this.b;
        switch (b) {
            case 0:
                h2aVar.o = false;
                h2aVar.l = false;
                return;
            case 1:
                h2aVar.o = false;
                return;
            case 2:
                h2aVar.k();
                return;
            case 3:
                h2aVar.g(false);
                return;
            default:
                if (!h2aVar.o) {
                    h2aVar.o = true;
                    ArrayList arrayList = new ArrayList(h2aVar.j);
                    wl7 a0 = wl7.a0(h2aVar.a);
                    a0.a.b(new aq9(h2aVar, a0, arrayList, (byte) 11));
                    return;
                }
                return;
        }
    }
}
