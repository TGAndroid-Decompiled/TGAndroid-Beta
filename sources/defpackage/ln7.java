package defpackage;

import java.util.ArrayList;
public final class ln7 implements Runnable {
    public final byte a;
    public final zn7 b;
    public final int c;
    public final y57 d;
    public final ArrayList e;

    public ln7(zn7 zn7Var, int i, y57 y57Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = zn7Var;
        this.c = i;
        this.d = y57Var;
        this.e = arrayList;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.o0(this.c, this.d, this.e);
                return;
            default:
                this.b.o0(this.c, this.d, this.e);
                return;
        }
    }
}
