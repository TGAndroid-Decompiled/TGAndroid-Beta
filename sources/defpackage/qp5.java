package defpackage;

import java.util.ArrayList;
public final class qp5 implements Runnable {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final boolean d;

    public qp5(int i, String str, boolean z) {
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
                or7.f(i).k(140, str, Boolean.valueOf(z));
                return;
            default:
                b6d b6dVar = (b6d) e6d.a.get(str);
                if (b6dVar != null && b6dVar.v != null) {
                    if (e6d.g.contains(b6dVar)) {
                        b6dVar.M = i;
                        b6dVar.v.m(i);
                        return;
                    }
                    b6dVar.M = i;
                    b6dVar.N = z;
                    ArrayList arrayList = e6d.f;
                    arrayList.remove(b6dVar);
                    arrayList.add(b6dVar);
                    e6d.o();
                    return;
                }
                return;
        }
    }

    public qp5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
