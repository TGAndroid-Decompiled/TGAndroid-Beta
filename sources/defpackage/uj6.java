package defpackage;

import java.util.ArrayList;
public final class uj6 implements Runnable {
    public final byte a;
    public final zj6 b;
    public final yj6 c;

    public uj6(zj6 zj6Var, yj6 yj6Var, byte b) {
        this.a = b;
        this.b = zj6Var;
        this.c = yj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yj6 yj6Var = this.c;
        zj6 zj6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = zj6Var.J;
                arrayList.remove(yj6Var);
                zj6Var.K.l(yj6Var.a);
                if (arrayList.isEmpty()) {
                    zj6.s();
                }
                ov7.e().k(286, new Object[0]);
                return;
            case 1:
                ArrayList arrayList2 = zj6Var.J;
                arrayList2.remove(yj6Var);
                zj6Var.K.l(yj6Var.a);
                if (arrayList2.isEmpty()) {
                    zj6.s();
                }
                ov7.e().k(286, new Object[0]);
                return;
            default:
                ArrayList arrayList3 = zj6Var.J;
                arrayList3.remove(yj6Var);
                zj6Var.K.l(yj6Var.a);
                if (arrayList3.isEmpty()) {
                    zj6.s();
                }
                ov7.e().k(286, new Object[0]);
                return;
        }
    }
}
