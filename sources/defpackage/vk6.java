package defpackage;

import java.util.ArrayList;
public final class vk6 implements Runnable {
    public final byte a;
    public final zk6 b;
    public final ArrayList c;

    public vk6(zk6 zk6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = zk6Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        zk6 zk6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = zk6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    yk6 yk6Var = (yk6) arrayList2.get(i);
                    zk6Var.a.k(yk6Var.a, yk6Var);
                }
                nm.h3(new vk6(zk6Var, arrayList, (byte) 1));
                return;
            default:
                zk6Var.M.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    yk6 yk6Var2 = (yk6) arrayList.get(i2);
                    zk6Var.N.k(yk6Var2.a, yk6Var2);
                }
                zk6.q();
                ex7.e().k(290, new Object[0]);
                return;
        }
    }
}
