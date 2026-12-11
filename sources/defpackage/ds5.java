package defpackage;

import java.util.ArrayList;
public final class ds5 implements Runnable {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final boolean d;

    public ds5(int i, String str, boolean z) {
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
                ru7.f(i).k(142, str, Boolean.valueOf(z));
                return;
            default:
                g9d g9dVar = (g9d) j9d.a.get(str);
                if (g9dVar != null && g9dVar.v != null) {
                    if (j9d.g.contains(g9dVar)) {
                        g9dVar.M = i;
                        g9dVar.v.m(i);
                        return;
                    }
                    g9dVar.M = i;
                    g9dVar.N = z;
                    ArrayList arrayList = j9d.f;
                    arrayList.remove(g9dVar);
                    arrayList.add(g9dVar);
                    j9d.o();
                    return;
                }
                return;
        }
    }

    public ds5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
