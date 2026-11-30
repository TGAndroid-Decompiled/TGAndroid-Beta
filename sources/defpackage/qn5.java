package defpackage;

import java.util.ArrayList;
public final class qn5 implements Runnable {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final boolean d;

    public qn5(int i, String str, boolean z) {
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
                ep7.f(i).k(140, str, Boolean.valueOf(z));
                return;
            default:
                e3d e3dVar = (e3d) h3d.a.get(str);
                if (e3dVar != null && e3dVar.v != null) {
                    if (h3d.g.contains(e3dVar)) {
                        e3dVar.M = i;
                        e3dVar.v.m(i);
                        return;
                    }
                    e3dVar.M = i;
                    e3dVar.N = z;
                    ArrayList arrayList = h3d.f;
                    arrayList.remove(e3dVar);
                    arrayList.add(e3dVar);
                    h3d.o();
                    return;
                }
                return;
        }
    }

    public qn5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
