package defpackage;

import java.io.File;
import java.util.ArrayList;
public final class es3 implements shc {
    public final byte a;
    public final is3 b;

    public es3(is3 is3Var, byte b) {
        this.a = b;
        this.b = is3Var;
    }

    @Override
    public final void a(Object obj) {
        File file;
        File file2;
        byte b = this.a;
        is3 is3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    cdb a = ((hs3) arrayList.get(i)).a();
                    if ((!a.v() && ((file = a.L) == null || !file.exists())) || currentTimeMillis - a.d > 604800000) {
                        arrayList3.add(a);
                    } else {
                        arrayList4.add(a);
                        arrayList2.add(Long.valueOf(a.b));
                    }
                }
                is3Var.c(arrayList3);
                is3Var.f = false;
                is3Var.e = true;
                dbb O1 = fg7.s1(is3Var.a).O1();
                int size = arrayList4.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList4.get(i2);
                    i2++;
                    cbb cbbVar = new cbb(O1, (cdb) obj2);
                    O1.c(cbbVar.K, cbbVar, O1.b, false);
                }
                nr7.f(O1.a).k(328, new Object[0]);
                return;
            default:
                ArrayList arrayList5 = (ArrayList) obj;
                is3Var.getClass();
                long currentTimeMillis2 = System.currentTimeMillis();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                    cdb a2 = ((hs3) arrayList5.get(i3)).a();
                    if ((!a2.v() && ((file2 = a2.L) == null || !file2.exists())) || (!a2.g ? currentTimeMillis2 - a2.d > 604800000 : currentTimeMillis2 > a2.J)) {
                        arrayList7.add(a2);
                    } else {
                        is3Var.b.add(a2);
                        arrayList6.add(Long.valueOf(a2.b));
                    }
                }
                is3Var.c(arrayList7);
                is3Var.d = false;
                is3Var.c = true;
                nr7.f(is3Var.a).k(331, new Object[0]);
                return;
        }
    }
}
