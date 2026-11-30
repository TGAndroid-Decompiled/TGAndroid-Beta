package defpackage;

import java.util.ArrayList;
public final class ie6 implements Runnable {
    public final byte a;
    public final me6 b;
    public final ArrayList c;

    public ie6(me6 me6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = me6Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        me6 me6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = me6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    le6 le6Var = (le6) arrayList2.get(i);
                    me6Var.a.k(le6Var.a, le6Var);
                }
                gl.d3(new ie6(me6Var, arrayList, (byte) 1));
                return;
            default:
                me6Var.J.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    le6 le6Var2 = (le6) arrayList.get(i2);
                    me6Var.K.k(le6Var2.a, le6Var2);
                }
                me6.q();
                ep7.e().k(284, new Object[0]);
                return;
        }
    }
}
