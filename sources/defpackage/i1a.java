package defpackage;

import java.util.ArrayList;
public final class i1a implements Runnable {
    public final byte a;
    public final k1a b;

    public i1a(k1a k1aVar, byte b) {
        this.a = b;
        this.b = k1aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k1a k1aVar = this.b;
        switch (b) {
            case 0:
                k1aVar.o = false;
                k1aVar.l = false;
                return;
            case 1:
                k1aVar.o = false;
                return;
            case 2:
                k1aVar.k();
                return;
            case 3:
                k1aVar.g(false);
                return;
            default:
                if (!k1aVar.o) {
                    k1aVar.o = true;
                    ArrayList arrayList = new ArrayList(k1aVar.j);
                    ml7 a0 = ml7.a0(k1aVar.a);
                    a0.a.b(new zt9(k1aVar, a0, arrayList, (byte) 8));
                    return;
                }
                return;
        }
    }
}
