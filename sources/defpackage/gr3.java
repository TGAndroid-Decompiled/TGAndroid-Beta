package defpackage;

import java.io.File;
import java.util.ArrayList;
public final class gr3 implements gfc {
    public final byte a;
    public final kr3 b;

    public gr3(kr3 kr3Var, byte b) {
        this.a = b;
        this.b = kr3Var;
    }

    @Override
    public final void a(Object obj) {
        File file;
        File file2;
        byte b = this.a;
        kr3 kr3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    rab a = ((jr3) arrayList.get(i)).a();
                    if ((!a.v() && ((file = a.L) == null || !file.exists())) || currentTimeMillis - a.d > 604800000) {
                        arrayList3.add(a);
                    } else {
                        arrayList4.add(a);
                        arrayList2.add(Long.valueOf(a.b));
                    }
                }
                kr3Var.c(arrayList3);
                kr3Var.f = false;
                kr3Var.e = true;
                s8b O1 = ce7.s1(kr3Var.a).O1();
                int size = arrayList4.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList4.get(i2);
                    i2++;
                    r8b r8bVar = new r8b(O1, (rab) obj2);
                    O1.c(r8bVar.K, r8bVar, O1.b, false);
                }
                ep7.f(O1.a).k(328, new Object[0]);
                return;
            default:
                ArrayList arrayList5 = (ArrayList) obj;
                kr3Var.getClass();
                long currentTimeMillis2 = System.currentTimeMillis();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                    rab a2 = ((jr3) arrayList5.get(i3)).a();
                    if ((!a2.v() && ((file2 = a2.L) == null || !file2.exists())) || (!a2.g ? currentTimeMillis2 - a2.d > 604800000 : currentTimeMillis2 > a2.J)) {
                        arrayList7.add(a2);
                    } else {
                        kr3Var.b.add(a2);
                        arrayList6.add(Long.valueOf(a2.b));
                    }
                }
                kr3Var.c(arrayList7);
                kr3Var.d = false;
                kr3Var.c = true;
                ep7.f(kr3Var.a).k(331, new Object[0]);
                return;
        }
    }
}
