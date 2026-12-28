package defpackage;

import java.io.File;
import java.util.ArrayList;
public final class lu3 implements d8f {
    public final byte a;
    public final pu3 b;

    public lu3(pu3 pu3Var, byte b) {
        this.a = b;
        this.b = pu3Var;
    }

    @Override
    public final void a(Object obj) {
        File file;
        File file2;
        byte b = this.a;
        pu3 pu3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    kgb a = ((ou3) arrayList.get(i)).a();
                    if ((!a.v() && ((file = a.L) == null || !file.exists())) || currentTimeMillis - a.d > 604800000) {
                        arrayList3.add(a);
                    } else {
                        arrayList4.add(a);
                        arrayList2.add(Long.valueOf(a.b));
                    }
                }
                pu3Var.c(arrayList3);
                pu3Var.f = false;
                pu3Var.e = true;
                deb S1 = gj7.w1(pu3Var.a).S1();
                int size = arrayList4.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList4.get(i2);
                    i2++;
                    ceb cebVar = new ceb(S1, (kgb) obj2);
                    S1.c(cebVar.N, cebVar, S1.b, false);
                }
                yv7.f(S1.a).k(334, new Object[0]);
                return;
            default:
                ArrayList arrayList5 = (ArrayList) obj;
                pu3Var.getClass();
                long currentTimeMillis2 = System.currentTimeMillis();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                    kgb a2 = ((ou3) arrayList5.get(i3)).a();
                    if ((!a2.v() && ((file2 = a2.L) == null || !file2.exists())) || (!a2.g ? currentTimeMillis2 - a2.d > 604800000 : currentTimeMillis2 > a2.J)) {
                        arrayList7.add(a2);
                    } else {
                        pu3Var.b.add(a2);
                        arrayList6.add(Long.valueOf(a2.b));
                    }
                }
                pu3Var.c(arrayList7);
                pu3Var.d = false;
                pu3Var.c = true;
                yv7.f(pu3Var.a).k(337, new Object[0]);
                return;
        }
    }
}
