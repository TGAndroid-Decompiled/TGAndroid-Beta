package defpackage;

import java.util.ArrayList;
public final class s87 implements Runnable {
    public final byte a;
    public final ci3 b;
    public final z77 c;
    public final ArrayList d;
    public final u87 e;

    public s87(u87 u87Var, ci3 ci3Var, z77 z77Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = u87Var;
        this.b = ci3Var;
        this.c = z77Var;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        z77 z77Var = this.c;
        u87 u87Var = this.e;
        ci3 ci3Var = this.b;
        switch (b) {
            case 0:
                ci3Var.N0(u87Var, z77Var, arrayList);
                return;
            default:
                ci3Var.N0(u87Var, z77Var, arrayList);
                return;
        }
    }
}
