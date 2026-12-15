package defpackage;

import java.util.ArrayList;
public final class dt5 implements Runnable {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final boolean d;

    public dt5(int i, String str, boolean z) {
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
                uv7.f(i).k(142, str, Boolean.valueOf(z));
                return;
            default:
                obd obdVar = (obd) rbd.a.get(str);
                if (obdVar != null && obdVar.v != null) {
                    if (rbd.g.contains(obdVar)) {
                        obdVar.M = i;
                        obdVar.v.m(i);
                        return;
                    }
                    obdVar.M = i;
                    obdVar.N = z;
                    ArrayList arrayList = rbd.f;
                    arrayList.remove(obdVar);
                    arrayList.add(obdVar);
                    rbd.o();
                    return;
                }
                return;
        }
    }

    public dt5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
