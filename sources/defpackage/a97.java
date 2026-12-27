package defpackage;

import java.util.ArrayList;
public final class a97 implements Runnable {
    public final byte a;
    public final bl3 b;
    public final h87 c;
    public final ArrayList d;
    public final c97 e;

    public a97(c97 c97Var, bl3 bl3Var, h87 h87Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = c97Var;
        this.b = bl3Var;
        this.c = h87Var;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        h87 h87Var = this.c;
        c97 c97Var = this.e;
        bl3 bl3Var = this.b;
        switch (b) {
            case 0:
                bl3Var.D(c97Var, h87Var, arrayList);
                return;
            default:
                bl3Var.D(c97Var, h87Var, arrayList);
                return;
        }
    }
}
