package defpackage;

import java.util.ArrayList;
public final class uo5 implements Runnable {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final boolean d;

    public uo5(int i, String str, boolean z) {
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
                lq7.f(i).k(140, str, Boolean.valueOf(z));
                return;
            default:
                w4d w4dVar = (w4d) z4d.a.get(str);
                if (w4dVar != null && w4dVar.v != null) {
                    if (z4d.g.contains(w4dVar)) {
                        w4dVar.M = i;
                        w4dVar.v.m(i);
                        return;
                    }
                    w4dVar.M = i;
                    w4dVar.N = z;
                    ArrayList arrayList = z4d.f;
                    arrayList.remove(w4dVar);
                    arrayList.add(w4dVar);
                    z4d.o();
                    return;
                }
                return;
        }
    }

    public uo5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
