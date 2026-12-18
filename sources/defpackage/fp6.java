package defpackage;

import java.util.ArrayList;
public final class fp6 implements Runnable {
    public final byte a;
    public final jp6 b;
    public final ArrayList c;

    public fp6(jp6 jp6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = jp6Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        jp6 jp6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = jp6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    ip6 ip6Var = (ip6) arrayList2.get(i);
                    jp6Var.a.k(ip6Var.a, ip6Var);
                }
                cm.f3(new fp6(jp6Var, arrayList, (byte) 1));
                return;
            default:
                jp6Var.M.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ip6 ip6Var2 = (ip6) arrayList.get(i2);
                    jp6Var.N.k(ip6Var2.a, ip6Var2);
                }
                jp6.q();
                v18.e().k(286, new Object[0]);
                return;
        }
    }
}
