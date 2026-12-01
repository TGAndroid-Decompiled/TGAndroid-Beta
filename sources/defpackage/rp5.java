package defpackage;

import java.util.ArrayList;
public final class rp5 implements Runnable {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final boolean d;

    public rp5(int i, String str, boolean z) {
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
                nr7.f(i).k(140, str, Boolean.valueOf(z));
                return;
            default:
                z5d z5dVar = (z5d) d6d.a.get(str);
                if (z5dVar != null && z5dVar.v != null) {
                    if (d6d.g.contains(z5dVar)) {
                        z5dVar.M = i;
                        z5dVar.v.m(i);
                        return;
                    }
                    z5dVar.M = i;
                    z5dVar.N = z;
                    ArrayList arrayList = d6d.f;
                    arrayList.remove(z5dVar);
                    arrayList.add(z5dVar);
                    d6d.o();
                    return;
                }
                return;
        }
    }

    public rp5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
