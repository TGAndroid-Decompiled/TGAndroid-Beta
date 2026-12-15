package defpackage;

import java.util.ArrayList;
public final class j2a implements Runnable {
    public final byte a;
    public final l2a b;

    public j2a(l2a l2aVar, byte b) {
        this.a = b;
        this.b = l2aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l2a l2aVar = this.b;
        switch (b) {
            case 0:
                l2aVar.o = false;
                l2aVar.l = false;
                return;
            case 1:
                l2aVar.o = false;
                return;
            case 2:
                l2aVar.k();
                return;
            case 3:
                l2aVar.g(false);
                return;
            default:
                if (!l2aVar.o) {
                    l2aVar.o = true;
                    ArrayList arrayList = new ArrayList(l2aVar.j);
                    am7 a0 = am7.a0(l2aVar.a);
                    a0.a.b(new fq9(l2aVar, a0, arrayList, (byte) 11));
                    return;
                }
                return;
        }
    }
}
