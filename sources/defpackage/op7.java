package defpackage;

import java.util.ArrayList;
public final class op7 implements Runnable {
    public final byte a;
    public final gq7 b;
    public final int c;
    public final a87 d;
    public final ArrayList e;

    public op7(gq7 gq7Var, int i, a87 a87Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = gq7Var;
        this.c = i;
        this.d = a87Var;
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
