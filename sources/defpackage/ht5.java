package defpackage;

import java.util.ArrayList;
public final class ht5 implements Runnable {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final boolean d;

    public ht5(int i, String str, boolean z) {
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
                yv7.f(i).k(142, str, Boolean.valueOf(z));
                return;
            default:
                cyf cyfVar = (cyf) fyf.a.get(str);
                if (cyfVar != null && cyfVar.v != null) {
                    if (fyf.g.contains(cyfVar)) {
                        cyfVar.M = i;
                        cyfVar.v.m(i);
                        return;
                    }
                    cyfVar.M = i;
                    cyfVar.N = z;
                    ArrayList arrayList = fyf.f;
                    arrayList.remove(cyfVar);
                    arrayList.add(cyfVar);
                    fyf.o();
                    return;
                }
                return;
        }
    }

    public ht5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
