package defpackage;

import java.util.ArrayList;
public final class ot5 implements Runnable {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final boolean d;

    public ot5(int i, String str, boolean z) {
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
                xw7.f(i).k(142, str, Boolean.valueOf(z));
                return;
            default:
                wed wedVar = (wed) zed.a.get(str);
                if (wedVar != null && wedVar.v != null) {
                    if (zed.g.contains(wedVar)) {
                        wedVar.M = i;
                        wedVar.v.m(i);
                        return;
                    }
                    wedVar.M = i;
                    wedVar.N = z;
                    ArrayList arrayList = zed.f;
                    arrayList.remove(wedVar);
                    arrayList.add(wedVar);
                    zed.o();
                    return;
                }
                return;
        }
    }

    public ot5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
