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
                kr7.f(i).k(140, str, Boolean.valueOf(z));
                return;
            default:
                x5d x5dVar = (x5d) a6d.a.get(str);
                if (x5dVar != null && x5dVar.v != null) {
                    if (a6d.g.contains(x5dVar)) {
                        x5dVar.M = i;
                        x5dVar.v.m(i);
                        return;
                    }
                    x5dVar.M = i;
                    x5dVar.N = z;
                    ArrayList arrayList = a6d.f;
                    arrayList.remove(x5dVar);
                    arrayList.add(x5dVar);
                    a6d.o();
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
