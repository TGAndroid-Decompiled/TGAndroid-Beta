package defpackage;

import java.util.ArrayList;
public final class lo5 implements Runnable {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final boolean d;

    public lo5(int i, String str, boolean z) {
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
                op7.f(i).k(140, str, Boolean.valueOf(z));
                return;
            default:
                o3d o3dVar = (o3d) r3d.a.get(str);
                if (o3dVar != null && o3dVar.v != null) {
                    if (r3d.g.contains(o3dVar)) {
                        o3dVar.M = i;
                        o3dVar.v.m(i);
                        return;
                    }
                    o3dVar.M = i;
                    o3dVar.N = z;
                    ArrayList arrayList = r3d.f;
                    arrayList.remove(o3dVar);
                    arrayList.add(o3dVar);
                    r3d.o();
                    return;
                }
                return;
        }
    }

    public lo5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
