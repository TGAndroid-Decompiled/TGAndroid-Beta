package defpackage;

import java.util.ArrayList;
public final class vj6 implements Runnable {
    public final byte a;
    public final zj6 b;
    public final ArrayList c;

    public vj6(zj6 zj6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = zj6Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        zj6 zj6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = zj6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    yj6 yj6Var = (yj6) arrayList2.get(i);
                    zj6Var.a.k(yj6Var.a, yj6Var);
                }
                bm.f3(new vj6(zj6Var, arrayList, (byte) 1));
                return;
            default:
                zj6Var.J.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    yj6 yj6Var2 = (yj6) arrayList.get(i2);
                    zj6Var.K.k(yj6Var2.a, yj6Var2);
                }
                zj6.q();
                ov7.e().k(286, new Object[0]);
                return;
        }
    }
}
