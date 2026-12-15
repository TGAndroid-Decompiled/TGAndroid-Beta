package defpackage;

import java.io.File;
import java.util.ArrayList;
public final class vt3 implements xmc {
    public final byte a;
    public final zt3 b;

    public vt3(zt3 zt3Var, byte b) {
        this.a = b;
        this.b = zt3Var;
    }

    @Override
    public final void a(Object obj) {
        File file;
        File file2;
        byte b = this.a;
        zt3 zt3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    dib a = ((yt3) arrayList.get(i)).a();
                    if ((!a.v() && ((file = a.L) == null || !file.exists())) || currentTimeMillis - a.d > 604800000) {
                        arrayList3.add(a);
                    } else {
                        arrayList4.add(a);
                        arrayList2.add(Long.valueOf(a.b));
                    }
                }
                zt3Var.c(arrayList3);
                zt3Var.f = false;
                zt3Var.e = true;
                bgb O1 = lj7.s1(zt3Var.a).O1();
                int size = arrayList4.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList4.get(i2);
                    i2++;
                    agb agbVar = new agb(O1, (dib) obj2);
                    O1.c(agbVar.K, agbVar, O1.b, false);
                }
                rv7.f(O1.a).k(330, new Object[0]);
                return;
            default:
                ArrayList arrayList5 = (ArrayList) obj;
                zt3Var.getClass();
                long currentTimeMillis2 = System.currentTimeMillis();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                    dib a2 = ((yt3) arrayList5.get(i3)).a();
                    if ((!a2.v() && ((file2 = a2.L) == null || !file2.exists())) || (!a2.g ? currentTimeMillis2 - a2.d > 604800000 : currentTimeMillis2 > a2.J)) {
                        arrayList7.add(a2);
                    } else {
                        zt3Var.b.add(a2);
                        arrayList6.add(Long.valueOf(a2.b));
                    }
                }
                zt3Var.c(arrayList7);
                zt3Var.d = false;
                zt3Var.c = true;
                rv7.f(zt3Var.a).k(333, new Object[0]);
                return;
        }
    }
}
