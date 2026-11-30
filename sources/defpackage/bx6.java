package defpackage;

import java.util.ArrayList;
public final class bx6 implements Runnable {
    public final byte a;
    public final e44 b;
    public final iw6 c;
    public final ArrayList d;
    public final dx6 e;

    public bx6(dx6 dx6Var, e44 e44Var, iw6 iw6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = dx6Var;
        this.b = e44Var;
        this.c = iw6Var;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        iw6 iw6Var = this.c;
        dx6 dx6Var = this.e;
        e44 e44Var = this.b;
        switch (b) {
            case 0:
                e44Var.P(dx6Var, iw6Var, arrayList);
                return;
            default:
                e44Var.P(dx6Var, iw6Var, arrayList);
                return;
        }
    }
}
