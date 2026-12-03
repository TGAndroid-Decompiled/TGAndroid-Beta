package defpackage;

import java.util.ArrayList;
public final class uz6 implements Runnable {
    public final byte a;
    public final ap3 b;
    public final bz6 c;
    public final ArrayList d;
    public final wz6 e;

    public uz6(wz6 wz6Var, ap3 ap3Var, bz6 bz6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = wz6Var;
        this.b = ap3Var;
        this.c = bz6Var;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        bz6 bz6Var = this.c;
        wz6 wz6Var = this.e;
        ap3 ap3Var = this.b;
        switch (b) {
            case 0:
                ap3Var.V(wz6Var, bz6Var, arrayList);
                return;
            default:
                ap3Var.V(wz6Var, bz6Var, arrayList);
                return;
        }
    }
}
