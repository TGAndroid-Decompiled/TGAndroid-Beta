package defpackage;

import java.util.ArrayList;
public final class oq6 implements Runnable {
    public final byte a;
    public final sq6 b;
    public final ArrayList c;

    public oq6(sq6 sq6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = sq6Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        sq6 sq6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = sq6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    rq6 rq6Var = (rq6) arrayList2.get(i);
                    sq6Var.a.k(rq6Var.a, rq6Var);
                }
                cn.g3(new oq6(sq6Var, arrayList, (byte) 1));
                return;
            default:
                sq6Var.M.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    rq6 rq6Var2 = (rq6) arrayList.get(i2);
                    sq6Var.N.k(rq6Var2.a, rq6Var2);
                }
                sq6.q();
                j38.e().k(290, new Object[0]);
                return;
        }
    }
}
