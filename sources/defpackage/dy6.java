package defpackage;

import java.util.ArrayList;
public final class dy6 implements Runnable {
    public final byte a;
    public final zh4 b;
    public final kx6 c;
    public final ArrayList d;
    public final fy6 e;

    public dy6(fy6 fy6Var, zh4 zh4Var, kx6 kx6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = fy6Var;
        this.b = zh4Var;
        this.c = kx6Var;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        kx6 kx6Var = this.c;
        fy6 fy6Var = this.e;
        zh4 zh4Var = this.b;
        switch (b) {
            case 0:
                zh4Var.Q(fy6Var, kx6Var, arrayList);
                return;
            default:
                zh4Var.Q(fy6Var, kx6Var, arrayList);
                return;
        }
    }
}
