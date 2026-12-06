package defpackage;

import java.util.ArrayList;
public final class ar5 implements Runnable {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final boolean d;

    public ar5(int i, String str, boolean z) {
        this.c = i;
        this.b = str;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        int i = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                yt7.f(i).k(142, str, Boolean.valueOf(z));
                return;
            default:
                w8d w8dVar = (w8d) z8d.a.get(str);
                if (w8dVar != null && w8dVar.v != null) {
                    if (z8d.g.contains(w8dVar)) {
                        w8dVar.M = i;
                        w8dVar.v.m(i);
                        return;
                    }
                    w8dVar.M = i;
                    w8dVar.N = z;
                    ArrayList arrayList = z8d.f;
                    arrayList.remove(w8dVar);
                    arrayList.add(w8dVar);
                    z8d.o();
                    return;
                }
                return;
        }
    }

    public ar5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
