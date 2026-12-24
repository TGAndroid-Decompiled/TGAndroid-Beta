package defpackage;

import java.util.ArrayList;
public final class e4a implements Runnable {
    public final byte a;
    public final h4a b;

    public e4a(h4a h4aVar, byte b) {
        this.a = b;
        this.b = h4aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h4a h4aVar = this.b;
        switch (b) {
            case 0:
                h4aVar.o = false;
                h4aVar.l = false;
                return;
            case 1:
                h4aVar.o = false;
                return;
            case 2:
                h4aVar.k();
                return;
            case 3:
                h4aVar.g(false);
                return;
            default:
                if (!h4aVar.o) {
                    h4aVar.o = true;
                    ArrayList arrayList = new ArrayList(h4aVar.j);
                    en7 a0 = en7.a0(h4aVar.a);
                    a0.a.b(new za9(h4aVar, a0, arrayList, (byte) 17));
                    return;
                }
                return;
        }
    }
}
