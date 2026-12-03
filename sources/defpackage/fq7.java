package defpackage;

import java.util.ArrayList;
public final class fq7 implements Runnable {
    public final byte a;
    public final wq7 b;
    public final int c;
    public final s87 d;
    public final ArrayList e;

    public fq7(wq7 wq7Var, int i, s87 s87Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = wq7Var;
        this.c = i;
        this.d = s87Var;
        this.e = arrayList;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.w0(this.c, this.d, this.e);
                return;
            default:
                this.b.w0(this.c, this.d, this.e);
                return;
        }
    }
}
