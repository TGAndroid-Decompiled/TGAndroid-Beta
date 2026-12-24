package defpackage;

import java.util.ArrayList;
public final class fz5 implements Runnable {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final boolean d;

    public fz5(int i, String str, boolean z) {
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
                j38.f(i).k(142, str, Boolean.valueOf(z));
                return;
            default:
                lod lodVar = (lod) ood.a.get(str);
                if (lodVar != null && lodVar.v != null) {
                    if (ood.g.contains(lodVar)) {
                        lodVar.M = i;
                        lodVar.v.m(i);
                        return;
                    }
                    lodVar.M = i;
                    lodVar.N = z;
                    ArrayList arrayList = ood.f;
                    arrayList.remove(lodVar);
                    arrayList.add(lodVar);
                    ood.o();
                    return;
                }
                return;
        }
    }

    public fz5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
