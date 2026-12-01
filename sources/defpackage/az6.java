package defpackage;

import java.util.ArrayList;
public final class az6 implements Runnable {
    public final byte a;
    public final eo3 b;
    public final hy6 c;
    public final ArrayList d;
    public final cz6 e;

    public az6(cz6 cz6Var, eo3 eo3Var, hy6 hy6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = cz6Var;
        this.b = eo3Var;
        this.c = hy6Var;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        hy6 hy6Var = this.c;
        cz6 cz6Var = this.e;
        eo3 eo3Var = this.b;
        switch (b) {
            case 0:
                eo3Var.N(cz6Var, hy6Var, arrayList);
                return;
            default:
                eo3Var.N(cz6Var, hy6Var, arrayList);
                return;
        }
    }
}
