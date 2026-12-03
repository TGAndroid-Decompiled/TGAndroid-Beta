package defpackage;

import java.util.ArrayList;
public final class mq5 implements Runnable {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final boolean d;

    public mq5(int i, String str, boolean z) {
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
                z6d z6dVar = (z6d) c7d.a.get(str);
                if (z6dVar != null && z6dVar.v != null) {
                    if (c7d.g.contains(z6dVar)) {
                        z6dVar.M = i;
                        z6dVar.v.m(i);
                        return;
                    }
                    z6dVar.M = i;
                    z6dVar.N = z;
                    ArrayList arrayList = c7d.f;
                    arrayList.remove(z6dVar);
                    arrayList.add(z6dVar);
                    c7d.o();
                    return;
                }
                return;
        }
    }

    public mq5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
