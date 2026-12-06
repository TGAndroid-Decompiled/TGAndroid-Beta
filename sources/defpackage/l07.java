package defpackage;

import java.util.ArrayList;
public final class l07 implements Runnable {
    public final byte a;
    public final pm4 b;
    public final sz6 c;
    public final ArrayList d;
    public final n07 e;

    public l07(n07 n07Var, pm4 pm4Var, sz6 sz6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = n07Var;
        this.b = pm4Var;
        this.c = sz6Var;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        sz6 sz6Var = this.c;
        n07 n07Var = this.e;
        pm4 pm4Var = this.b;
        switch (b) {
            case 0:
                pm4Var.X(n07Var, sz6Var, arrayList);
                return;
            default:
                pm4Var.X(n07Var, sz6Var, arrayList);
                return;
        }
    }
}
