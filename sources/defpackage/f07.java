package defpackage;

import java.util.ArrayList;
public final class f07 implements Runnable {
    public final byte a;
    public final ap3 b;
    public final mz6 c;
    public final ArrayList d;
    public final h07 e;

    public f07(h07 h07Var, ap3 ap3Var, mz6 mz6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = h07Var;
        this.b = ap3Var;
        this.c = mz6Var;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        mz6 mz6Var = this.c;
        h07 h07Var = this.e;
        ap3 ap3Var = this.b;
        switch (b) {
            case 0:
                ap3Var.J(h07Var, mz6Var, arrayList);
                return;
            default:
                ap3Var.J(h07Var, mz6Var, arrayList);
                return;
        }
    }
}
