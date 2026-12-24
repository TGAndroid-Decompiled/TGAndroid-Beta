package defpackage;

import java.util.ArrayList;
public final class lk6 implements Runnable {
    public final byte a;
    public final qk6 b;
    public final pk6 c;

    public lk6(qk6 qk6Var, pk6 pk6Var, byte b) {
        this.a = b;
        this.b = qk6Var;
        this.c = pk6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pk6 pk6Var = this.c;
        qk6 qk6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = qk6Var.J;
                arrayList.remove(pk6Var);
                qk6Var.K.l(pk6Var.a);
                if (arrayList.isEmpty()) {
                    qk6.s();
                }
                xw7.e().k(289, new Object[0]);
                return;
            case 1:
                ArrayList arrayList2 = qk6Var.J;
                arrayList2.remove(pk6Var);
                qk6Var.K.l(pk6Var.a);
                if (arrayList2.isEmpty()) {
                    qk6.s();
                }
                xw7.e().k(289, new Object[0]);
                return;
            default:
                ArrayList arrayList3 = qk6Var.J;
                arrayList3.remove(pk6Var);
                qk6Var.K.l(pk6Var.a);
                if (arrayList3.isEmpty()) {
                    qk6.s();
                }
                xw7.e().k(289, new Object[0]);
                return;
        }
    }
}
