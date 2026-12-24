package defpackage;

import java.util.ArrayList;
public final class h37 implements Runnable {
    public final byte a;
    public final zd3 b;
    public final o27 c;
    public final ArrayList d;
    public final j37 e;

    public h37(j37 j37Var, zd3 zd3Var, o27 o27Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = j37Var;
        this.b = zd3Var;
        this.c = o27Var;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        o27 o27Var = this.c;
        j37 j37Var = this.e;
        zd3 zd3Var = this.b;
        switch (b) {
            case 0:
                zd3Var.D0(j37Var, o27Var, arrayList);
                return;
            default:
                zd3Var.D0(j37Var, o27Var, arrayList);
                return;
        }
    }
}
