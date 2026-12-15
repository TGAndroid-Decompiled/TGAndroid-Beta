package defpackage;

import java.util.ArrayList;
public final class at5 implements Runnable {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final boolean d;

    public at5(int i, String str, boolean z) {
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
                rv7.f(i).k(142, str, Boolean.valueOf(z));
                return;
            default:
                kbd kbdVar = (kbd) nbd.a.get(str);
                if (kbdVar != null && kbdVar.v != null) {
                    if (nbd.g.contains(kbdVar)) {
                        kbdVar.M = i;
                        kbdVar.v.m(i);
                        return;
                    }
                    kbdVar.M = i;
                    kbdVar.N = z;
                    ArrayList arrayList = nbd.f;
                    arrayList.remove(kbdVar);
                    arrayList.add(kbdVar);
                    nbd.o();
                    return;
                }
                return;
        }
    }

    public at5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
