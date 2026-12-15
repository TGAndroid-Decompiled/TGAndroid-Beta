package defpackage;

import java.util.ArrayList;
public final class bt5 implements Runnable {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final boolean d;

    public bt5(int i, String str, boolean z) {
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
                sv7.f(i).k(142, str, Boolean.valueOf(z));
                return;
            default:
                mbd mbdVar = (mbd) pbd.a.get(str);
                if (mbdVar != null && mbdVar.v != null) {
                    if (pbd.g.contains(mbdVar)) {
                        mbdVar.M = i;
                        mbdVar.v.m(i);
                        return;
                    }
                    mbdVar.M = i;
                    mbdVar.N = z;
                    ArrayList arrayList = pbd.f;
                    arrayList.remove(mbdVar);
                    arrayList.add(mbdVar);
                    pbd.o();
                    return;
                }
                return;
        }
    }

    public bt5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
