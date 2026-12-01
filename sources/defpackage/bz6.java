package defpackage;

import java.util.ArrayList;
public final class bz6 implements Runnable {
    public final byte a;
    public final fo3 b;
    public final iy6 c;
    public final ArrayList d;
    public final dz6 e;

    public bz6(dz6 dz6Var, fo3 fo3Var, iy6 iy6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = dz6Var;
        this.b = fo3Var;
        this.c = iy6Var;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        iy6 iy6Var = this.c;
        dz6 dz6Var = this.e;
        fo3 fo3Var = this.b;
        switch (b) {
            case 0:
                fo3Var.N(dz6Var, iy6Var, arrayList);
                return;
            default:
                fo3Var.N(dz6Var, iy6Var, arrayList);
                return;
        }
    }
}
