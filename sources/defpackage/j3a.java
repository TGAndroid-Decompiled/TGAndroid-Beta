package defpackage;

import java.util.ArrayList;
public final class j3a implements Runnable {
    public final byte a;
    public final n3a b;

    public j3a(n3a n3aVar, byte b) {
        this.a = b;
        this.b = n3aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n3a n3aVar = this.b;
        switch (b) {
            case 0:
                n3aVar.o = false;
                n3aVar.l = false;
                return;
            case 1:
                n3aVar.o = false;
                return;
            case 2:
                n3aVar.k();
                return;
            case 3:
                n3aVar.g(false);
                return;
            default:
                if (!n3aVar.o) {
                    n3aVar.o = true;
                    ArrayList arrayList = new ArrayList(n3aVar.j);
                    cn7 c0 = cn7.c0(n3aVar.a);
                    c0.a.b(new e49(n3aVar, c0, arrayList, (byte) 20));
                    return;
                }
                return;
        }
    }
}
