package defpackage;

import java.io.File;
import java.util.ArrayList;
public final class ds3 implements rfc {
    public final byte a;
    public final hs3 b;

    public ds3(hs3 hs3Var, byte b) {
        this.a = b;
        this.b = hs3Var;
    }

    @Override
    public final void a(Object obj) {
        File file;
        File file2;
        byte b = this.a;
        hs3 hs3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    zab a = ((gs3) arrayList.get(i)).a();
                    if ((!a.v() && ((file = a.L) == null || !file.exists())) || currentTimeMillis - a.d > 604800000) {
                        arrayList3.add(a);
                    } else {
                        arrayList4.add(a);
                        arrayList2.add(Long.valueOf(a.b));
                    }
                }
                hs3Var.c(arrayList3);
                hs3Var.f = false;
                hs3Var.e = true;
                z8b P1 = ye7.t1(hs3Var.a).P1();
                int size = arrayList4.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList4.get(i2);
                    i2++;
                    y8b y8bVar = new y8b(P1, (zab) obj2);
                    P1.c(y8bVar.K, y8bVar, P1.b, false);
                }
                op7.f(P1.a).k(328, new Object[0]);
                return;
            default:
                ArrayList arrayList5 = (ArrayList) obj;
                hs3Var.getClass();
                long currentTimeMillis2 = System.currentTimeMillis();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                    zab a2 = ((gs3) arrayList5.get(i3)).a();
                    if ((!a2.v() && ((file2 = a2.L) == null || !file2.exists())) || (!a2.g ? currentTimeMillis2 - a2.d > 604800000 : currentTimeMillis2 > a2.J)) {
                        arrayList7.add(a2);
                    } else {
                        hs3Var.b.add(a2);
                        arrayList6.add(Long.valueOf(a2.b));
                    }
                }
                hs3Var.c(arrayList7);
                hs3Var.d = false;
                hs3Var.c = true;
                op7.f(hs3Var.a).k(331, new Object[0]);
                return;
        }
    }
}
