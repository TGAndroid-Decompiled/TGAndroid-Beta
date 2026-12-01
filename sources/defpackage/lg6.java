package defpackage;

import java.util.ArrayList;
public final class lg6 implements Runnable {
    public final byte a;
    public final pg6 b;
    public final ArrayList c;

    public lg6(pg6 pg6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = pg6Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        pg6 pg6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = pg6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    og6 og6Var = (og6) arrayList2.get(i);
                    pg6Var.a.k(og6Var.a, og6Var);
                }
                gl.d3(new lg6(pg6Var, arrayList, (byte) 1));
                return;
            default:
                pg6Var.J.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    og6 og6Var2 = (og6) arrayList.get(i2);
                    pg6Var.K.k(og6Var2.a, og6Var2);
                }
                pg6.q();
                nr7.e().k(284, new Object[0]);
                return;
        }
    }
}
