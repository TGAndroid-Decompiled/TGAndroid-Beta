package defpackage;

import java.util.ArrayList;
public final class kq5 implements Runnable {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final boolean d;

    public kq5(int i, String str, boolean z) {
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
                ds7.f(i).k(140, str, Boolean.valueOf(z));
                return;
            default:
                x6d x6dVar = (x6d) b7d.a.get(str);
                if (x6dVar != null && x6dVar.v != null) {
                    if (b7d.g.contains(x6dVar)) {
                        x6dVar.M = i;
                        x6dVar.v.m(i);
                        return;
                    }
                    x6dVar.M = i;
                    x6dVar.N = z;
                    ArrayList arrayList = b7d.f;
                    arrayList.remove(x6dVar);
                    arrayList.add(x6dVar);
                    b7d.o();
                    return;
                }
                return;
        }
    }

    public kq5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
