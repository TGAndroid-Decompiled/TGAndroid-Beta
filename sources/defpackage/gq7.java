package defpackage;

import java.util.ArrayList;
public final class gq7 implements Runnable {
    public final byte a;
    public final xq7 b;
    public final int c;
    public final u87 d;
    public final ArrayList e;

    public gq7(xq7 xq7Var, int i, u87 u87Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = xq7Var;
        this.c = i;
        this.d = u87Var;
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
