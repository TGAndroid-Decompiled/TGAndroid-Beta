package defpackage;

import java.util.ArrayList;
public final class cq5 implements Runnable {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final boolean d;

    public cq5(int i, String str, boolean z) {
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
                ws7.f(i).k(142, str, Boolean.valueOf(z));
                return;
            default:
                n9g n9gVar = (n9g) q9g.a.get(str);
                if (n9gVar != null && n9gVar.v != null) {
                    if (q9g.g.contains(n9gVar)) {
                        n9gVar.M = i;
                        n9gVar.v.m(i);
                        return;
                    }
                    n9gVar.M = i;
                    n9gVar.N = z;
                    ArrayList arrayList = q9g.f;
                    arrayList.remove(n9gVar);
                    arrayList.add(n9gVar);
                    q9g.o();
                    return;
                }
                return;
        }
    }

    public cq5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
