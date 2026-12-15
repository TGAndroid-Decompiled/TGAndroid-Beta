package defpackage;

import java.util.ArrayList;
public final class e27 implements Runnable {
    public final byte a;
    public final w64 b;
    public final l17 c;
    public final ArrayList d;
    public final g27 e;

    public e27(g27 g27Var, w64 w64Var, l17 l17Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = g27Var;
        this.b = w64Var;
        this.c = l17Var;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        l17 l17Var = this.c;
        g27 g27Var = this.e;
        w64 w64Var = this.b;
        switch (b) {
            case 0:
                w64Var.n0(g27Var, l17Var, arrayList);
                return;
            default:
                w64Var.n0(g27Var, l17Var, arrayList);
                return;
        }
    }
}
