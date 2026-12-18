package defpackage;

import java.io.File;
import java.util.ArrayList;
public final class mw3 implements yvc {
    public final byte a;
    public final qw3 b;

    public mw3(qw3 qw3Var, byte b) {
        this.a = b;
        this.b = qw3Var;
    }

    @Override
    public final void a(Object obj) {
        File file;
        File file2;
        byte b = this.a;
        qw3 qw3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    aqb a = ((pw3) arrayList.get(i)).a();
                    if ((!a.v() && ((file = a.L) == null || !file.exists())) || currentTimeMillis - a.d > 604800000) {
                        arrayList3.add(a);
                    } else {
                        arrayList4.add(a);
                        arrayList2.add(Long.valueOf(a.b));
                    }
                }
                qw3Var.c(arrayList3);
                qw3Var.f = false;
                qw3Var.e = true;
                vnb O1 = ep7.s1(qw3Var.a).O1();
                int size = arrayList4.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList4.get(i2);
                    i2++;
                    unb unbVar = new unb(O1, (aqb) obj2);
                    O1.c(unbVar.N, unbVar, O1.b, false);
                }
                v18.f(O1.a).k(330, new Object[0]);
                return;
            default:
                ArrayList arrayList5 = (ArrayList) obj;
                qw3Var.getClass();
                long currentTimeMillis2 = System.currentTimeMillis();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                    aqb a2 = ((pw3) arrayList5.get(i3)).a();
                    if ((!a2.v() && ((file2 = a2.L) == null || !file2.exists())) || (!a2.g ? currentTimeMillis2 - a2.d > 604800000 : currentTimeMillis2 > a2.J)) {
                        arrayList7.add(a2);
                    } else {
                        qw3Var.b.add(a2);
                        arrayList6.add(Long.valueOf(a2.b));
                    }
                }
                qw3Var.c(arrayList7);
                qw3Var.d = false;
                qw3Var.c = true;
                v18.f(qw3Var.a).k(333, new Object[0]);
                return;
        }
    }
}
