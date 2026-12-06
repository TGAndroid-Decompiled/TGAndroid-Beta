package defpackage;

import java.io.File;
import java.util.ArrayList;
public final class dt3 implements mkc {
    public final byte a;
    public final ht3 b;

    public dt3(ht3 ht3Var, byte b) {
        this.a = b;
        this.b = ht3Var;
    }

    @Override
    public final void a(Object obj) {
        File file;
        File file2;
        byte b = this.a;
        ht3 ht3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    ufb a = ((gt3) arrayList.get(i)).a();
                    if ((!a.v() && ((file = a.L) == null || !file.exists())) || currentTimeMillis - a.d > 604800000) {
                        arrayList3.add(a);
                    } else {
                        arrayList4.add(a);
                        arrayList2.add(Long.valueOf(a.b));
                    }
                }
                ht3Var.c(arrayList3);
                ht3Var.f = false;
                ht3Var.e = true;
                vdb O1 = qh7.s1(ht3Var.a).O1();
                int size = arrayList4.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList4.get(i2);
                    i2++;
                    udb udbVar = new udb(O1, (ufb) obj2);
                    O1.c(udbVar.K, udbVar, O1.b, false);
                }
                yt7.f(O1.a).k(330, new Object[0]);
                return;
            default:
                ArrayList arrayList5 = (ArrayList) obj;
                ht3Var.getClass();
                long currentTimeMillis2 = System.currentTimeMillis();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                    ufb a2 = ((gt3) arrayList5.get(i3)).a();
                    if ((!a2.v() && ((file2 = a2.L) == null || !file2.exists())) || (!a2.g ? currentTimeMillis2 - a2.d > 604800000 : currentTimeMillis2 > a2.J)) {
                        arrayList7.add(a2);
                    } else {
                        ht3Var.b.add(a2);
                        arrayList6.add(Long.valueOf(a2.b));
                    }
                }
                ht3Var.c(arrayList7);
                ht3Var.d = false;
                ht3Var.c = true;
                yt7.f(ht3Var.a).k(333, new Object[0]);
                return;
        }
    }
}
