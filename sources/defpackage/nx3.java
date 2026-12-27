package defpackage;

import java.io.File;
import java.util.ArrayList;
public final class nx3 implements qhe {
    public final byte a;
    public final rx3 b;

    public nx3(rx3 rx3Var, byte b) {
        this.a = b;
        this.b = rx3Var;
    }

    @Override
    public final void a(Object obj) {
        File file;
        File file2;
        byte b = this.a;
        rx3 rx3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    urb a = ((qx3) arrayList.get(i)).a();
                    if ((!a.v() && ((file = a.L) == null || !file.exists())) || currentTimeMillis - a.d > 604800000) {
                        arrayList3.add(a);
                    } else {
                        arrayList4.add(a);
                        arrayList2.add(Long.valueOf(a.b));
                    }
                }
                rx3Var.c(arrayList3);
                rx3Var.f = false;
                rx3Var.e = true;
                npb S1 = kq7.w1(rx3Var.a).S1();
                int size = arrayList4.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList4.get(i2);
                    i2++;
                    mpb mpbVar = new mpb(S1, (urb) obj2);
                    S1.c(mpbVar.N, mpbVar, S1.b, false);
                }
                e38.f(S1.a).k(334, new Object[0]);
                return;
            default:
                ArrayList arrayList5 = (ArrayList) obj;
                rx3Var.getClass();
                long currentTimeMillis2 = System.currentTimeMillis();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                    urb a2 = ((qx3) arrayList5.get(i3)).a();
                    if ((!a2.v() && ((file2 = a2.L) == null || !file2.exists())) || (!a2.g ? currentTimeMillis2 - a2.d > 604800000 : currentTimeMillis2 > a2.J)) {
                        arrayList7.add(a2);
                    } else {
                        rx3Var.b.add(a2);
                        arrayList6.add(Long.valueOf(a2.b));
                    }
                }
                rx3Var.c(arrayList7);
                rx3Var.d = false;
                rx3Var.c = true;
                e38.f(rx3Var.a).k(337, new Object[0]);
                return;
        }
    }
}
