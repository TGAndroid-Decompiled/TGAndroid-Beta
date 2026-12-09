package defpackage;

import java.io.File;
import java.util.ArrayList;
public final class ht3 implements glc {
    public final byte a;
    public final lt3 b;

    public ht3(lt3 lt3Var, byte b) {
        this.a = b;
        this.b = lt3Var;
    }

    @Override
    public final void a(Object obj) {
        File file;
        File file2;
        byte b = this.a;
        lt3 lt3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    pgb a = ((kt3) arrayList.get(i)).a();
                    if ((!a.v() && ((file = a.L) == null || !file.exists())) || currentTimeMillis - a.d > 604800000) {
                        arrayList3.add(a);
                    } else {
                        arrayList4.add(a);
                        arrayList2.add(Long.valueOf(a.b));
                    }
                }
                lt3Var.c(arrayList3);
                lt3Var.f = false;
                lt3Var.e = true;
                reb O1 = xi7.s1(lt3Var.a).O1();
                int size = arrayList4.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList4.get(i2);
                    i2++;
                    qeb qebVar = new qeb(O1, (pgb) obj2);
                    O1.c(qebVar.K, qebVar, O1.b, false);
                }
                dv7.f(O1.a).k(330, new Object[0]);
                return;
            default:
                ArrayList arrayList5 = (ArrayList) obj;
                lt3Var.getClass();
                long currentTimeMillis2 = System.currentTimeMillis();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                    pgb a2 = ((kt3) arrayList5.get(i3)).a();
                    if ((!a2.v() && ((file2 = a2.L) == null || !file2.exists())) || (!a2.g ? currentTimeMillis2 - a2.d > 604800000 : currentTimeMillis2 > a2.J)) {
                        arrayList7.add(a2);
                    } else {
                        lt3Var.b.add(a2);
                        arrayList6.add(Long.valueOf(a2.b));
                    }
                }
                lt3Var.c(arrayList7);
                lt3Var.d = false;
                lt3Var.c = true;
                dv7.f(lt3Var.a).k(333, new Object[0]);
                return;
        }
    }
}
