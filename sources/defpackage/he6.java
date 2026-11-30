package defpackage;

import java.util.ArrayList;
public final class he6 implements Runnable {
    public final byte a;
    public final me6 b;
    public final le6 c;

    public he6(me6 me6Var, le6 le6Var, byte b) {
        this.a = b;
        this.b = me6Var;
        this.c = le6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        le6 le6Var = this.c;
        me6 me6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = me6Var.J;
                arrayList.remove(le6Var);
                me6Var.K.l(le6Var.a);
                if (arrayList.isEmpty()) {
                    me6.s();
                }
                ep7.e().k(284, new Object[0]);
                return;
            case 1:
                ArrayList arrayList2 = me6Var.J;
                arrayList2.remove(le6Var);
                me6Var.K.l(le6Var.a);
                if (arrayList2.isEmpty()) {
                    me6.s();
                }
                ep7.e().k(284, new Object[0]);
                return;
            default:
                ArrayList arrayList3 = me6Var.J;
                arrayList3.remove(le6Var);
                me6Var.K.l(le6Var.a);
                if (arrayList3.isEmpty()) {
                    me6.s();
                }
                ep7.e().k(284, new Object[0]);
                return;
        }
    }
}
