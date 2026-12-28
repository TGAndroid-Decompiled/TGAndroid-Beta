package defpackage;

import java.util.ArrayList;
public final class q1a implements Runnable {
    public final byte a;
    public final s1a b;

    public q1a(s1a s1aVar, byte b) {
        this.a = b;
        this.b = s1aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s1a s1aVar = this.b;
        switch (b) {
            case 0:
                s1aVar.o = false;
                s1aVar.l = false;
                return;
            case 1:
                s1aVar.o = false;
                return;
            case 2:
                s1aVar.k();
                return;
            case 3:
                s1aVar.g(false);
                return;
            default:
                if (!s1aVar.o) {
                    s1aVar.o = true;
                    ArrayList arrayList = new ArrayList(s1aVar.j);
                    xl7 b0 = xl7.b0(s1aVar.a);
                    b0.a.b(new d89(s1aVar, b0, arrayList, (byte) 18));
                    return;
                }
                return;
        }
    }
}
