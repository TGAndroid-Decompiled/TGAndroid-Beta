package defpackage;

import java.util.ArrayList;
public final class bz5 implements Runnable {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final boolean d;

    public bz5(int i, String str, boolean z) {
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
                v28.f(i).k(142, str, Boolean.valueOf(z));
                return;
            default:
                dnd dndVar = (dnd) gnd.a.get(str);
                if (dndVar != null && dndVar.v != null) {
                    if (gnd.g.contains(dndVar)) {
                        dndVar.M = i;
                        dndVar.v.m(i);
                        return;
                    }
                    dndVar.M = i;
                    dndVar.N = z;
                    ArrayList arrayList = gnd.f;
                    arrayList.remove(dndVar);
                    arrayList.add(dndVar);
                    gnd.o();
                    return;
                }
                return;
        }
    }

    public bz5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
