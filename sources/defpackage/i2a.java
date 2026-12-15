package defpackage;

import java.util.ArrayList;
public final class i2a implements Runnable {
    public final byte a;
    public final k2a b;

    public i2a(k2a k2aVar, byte b) {
        this.a = b;
        this.b = k2aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k2a k2aVar = this.b;
        switch (b) {
            case 0:
                k2aVar.o = false;
                k2aVar.l = false;
                return;
            case 1:
                k2aVar.o = false;
                return;
            case 2:
                k2aVar.k();
                return;
            case 3:
                k2aVar.g(false);
                return;
            default:
                if (!k2aVar.o) {
                    k2aVar.o = true;
                    ArrayList arrayList = new ArrayList(k2aVar.j);
                    zl7 a0 = zl7.a0(k2aVar.a);
                    a0.a.b(new eq9(k2aVar, a0, arrayList, (byte) 11));
                    return;
                }
                return;
        }
    }
}
