package defpackage;

import java.util.ArrayList;
public final class jt5 implements Runnable {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final boolean d;

    public jt5(int i, String str, boolean z) {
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
                ex7.f(i).k(142, str, Boolean.valueOf(z));
                return;
            default:
                w1g w1gVar = (w1g) z1g.a.get(str);
                if (w1gVar != null && w1gVar.v != null) {
                    if (z1g.g.contains(w1gVar)) {
                        w1gVar.M = i;
                        w1gVar.v.m(i);
                        return;
                    }
                    w1gVar.M = i;
                    w1gVar.N = z;
                    ArrayList arrayList = z1g.f;
                    arrayList.remove(w1gVar);
                    arrayList.add(w1gVar);
                    z1g.o();
                    return;
                }
                return;
        }
    }

    public jt5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
