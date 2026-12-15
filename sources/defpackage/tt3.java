package defpackage;

import java.io.File;
import java.util.ArrayList;
public final class tt3 implements qmc {
    public final byte a;
    public final xt3 b;

    public tt3(xt3 xt3Var, byte b) {
        this.a = b;
        this.b = xt3Var;
    }

    @Override
    public final void a(Object obj) {
        File file;
        File file2;
        byte b = this.a;
        xt3 xt3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    whb a = ((wt3) arrayList.get(i)).a();
                    if ((!a.v() && ((file = a.L) == null || !file.exists())) || currentTimeMillis - a.d > 604800000) {
                        arrayList3.add(a);
                    } else {
                        arrayList4.add(a);
                        arrayList2.add(Long.valueOf(a.b));
                    }
                }
                xt3Var.c(arrayList3);
                xt3Var.f = false;
                xt3Var.e = true;
                yfb O1 = ij7.s1(xt3Var.a).O1();
                int size = arrayList4.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList4.get(i2);
                    i2++;
                    xfb xfbVar = new xfb(O1, (whb) obj2);
                    O1.c(xfbVar.K, xfbVar, O1.b, false);
                }
                ov7.f(O1.a).k(330, new Object[0]);
                return;
            default:
                ArrayList arrayList5 = (ArrayList) obj;
                xt3Var.getClass();
                long currentTimeMillis2 = System.currentTimeMillis();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                    whb a2 = ((wt3) arrayList5.get(i3)).a();
                    if ((!a2.v() && ((file2 = a2.L) == null || !file2.exists())) || (!a2.g ? currentTimeMillis2 - a2.d > 604800000 : currentTimeMillis2 > a2.J)) {
                        arrayList7.add(a2);
                    } else {
                        xt3Var.b.add(a2);
                        arrayList6.add(Long.valueOf(a2.b));
                    }
                }
                xt3Var.c(arrayList7);
                xt3Var.d = false;
                xt3Var.c = true;
                ov7.f(xt3Var.a).k(333, new Object[0]);
                return;
        }
    }
}
