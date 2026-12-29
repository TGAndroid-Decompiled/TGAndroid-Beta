package defpackage;

import java.util.ArrayList;
public final class j37 implements Runnable {
    public final byte a;
    public final zd3 b;
    public final q27 c;
    public final ArrayList d;
    public final l37 e;

    public j37(l37 l37Var, zd3 zd3Var, q27 q27Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = l37Var;
        this.b = zd3Var;
        this.c = q27Var;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        q27 q27Var = this.c;
        l37 l37Var = this.e;
        zd3 zd3Var = this.b;
        switch (b) {
            case 0:
                zd3Var.v0(l37Var, q27Var, arrayList);
                return;
            default:
                zd3Var.v0(l37Var, q27Var, arrayList);
                return;
        }
    }
}
