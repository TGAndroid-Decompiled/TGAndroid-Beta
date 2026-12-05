package defpackage;

import java.util.ArrayList;
public final class tq5 implements Runnable {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final boolean d;

    public tq5(int i, String str, boolean z) {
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
                rt7.f(i).k(142, str, Boolean.valueOf(z));
                return;
            default:
                q8d q8dVar = (q8d) t8d.a.get(str);
                if (q8dVar != null && q8dVar.v != null) {
                    if (t8d.g.contains(q8dVar)) {
                        q8dVar.M = i;
                        q8dVar.v.m(i);
                        return;
                    }
                    q8dVar.M = i;
                    q8dVar.N = z;
                    ArrayList arrayList = t8d.f;
                    arrayList.remove(q8dVar);
                    arrayList.add(q8dVar);
                    t8d.o();
                    return;
                }
                return;
        }
    }

    public tq5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
