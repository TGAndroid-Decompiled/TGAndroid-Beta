package defpackage;

import java.util.ArrayList;
public final class es5 implements Runnable {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final boolean d;

    public es5(int i, String str, boolean z) {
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
                dv7.f(i).k(142, str, Boolean.valueOf(z));
                return;
            default:
                p9d p9dVar = (p9d) s9d.a.get(str);
                if (p9dVar != null && p9dVar.v != null) {
                    if (s9d.g.contains(p9dVar)) {
                        p9dVar.M = i;
                        p9dVar.v.m(i);
                        return;
                    }
                    p9dVar.M = i;
                    p9dVar.N = z;
                    ArrayList arrayList = s9d.f;
                    arrayList.remove(p9dVar);
                    arrayList.add(p9dVar);
                    s9d.o();
                    return;
                }
                return;
        }
    }

    public es5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
