package defpackage;

import java.util.ArrayList;
public final class lq5 implements Runnable {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final boolean d;

    public lq5(int i, String str, boolean z) {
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
                es7.f(i).k(140, str, Boolean.valueOf(z));
                return;
            default:
                y6d y6dVar = (y6d) c7d.a.get(str);
                if (y6dVar != null && y6dVar.v != null) {
                    if (c7d.g.contains(y6dVar)) {
                        y6dVar.M = i;
                        y6dVar.v.m(i);
                        return;
                    }
                    y6dVar.M = i;
                    y6dVar.N = z;
                    ArrayList arrayList = c7d.f;
                    arrayList.remove(y6dVar);
                    arrayList.add(y6dVar);
                    c7d.o();
                    return;
                }
                return;
        }
    }

    public lq5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
