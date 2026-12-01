package defpackage;

import java.util.ArrayList;
public final class qp7 implements Runnable {
    public final byte a;
    public final hq7 b;
    public final int c;
    public final z77 d;
    public final ArrayList e;

    public qp7(hq7 hq7Var, int i, z77 z77Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = hq7Var;
        this.c = i;
        this.d = z77Var;
        this.e = arrayList;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.v0(this.c, this.d, this.e);
                return;
            default:
                this.b.v0(this.c, this.d, this.e);
                return;
        }
    }
}
