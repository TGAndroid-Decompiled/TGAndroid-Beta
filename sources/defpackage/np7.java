package defpackage;

import java.util.ArrayList;
public final class np7 implements Runnable {
    public final byte a;
    public final dq7 b;
    public final int c;
    public final z77 d;
    public final ArrayList e;

    public np7(dq7 dq7Var, int i, z77 z77Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = dq7Var;
        this.c = i;
        this.d = z77Var;
        this.e = arrayList;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.r0(this.c, this.d, this.e);
                return;
            default:
                this.b.r0(this.c, this.d, this.e);
                return;
        }
    }
}
