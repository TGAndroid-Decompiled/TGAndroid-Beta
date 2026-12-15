package defpackage;

import java.util.ArrayList;
public final class c27 implements Runnable {
    public final byte a;
    public final w64 b;
    public final j17 c;
    public final ArrayList d;
    public final e27 e;

    public c27(e27 e27Var, w64 w64Var, j17 j17Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = e27Var;
        this.b = w64Var;
        this.c = j17Var;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        j17 j17Var = this.c;
        e27 e27Var = this.e;
        w64 w64Var = this.b;
        switch (b) {
            case 0:
                w64Var.n0(e27Var, j17Var, arrayList);
                return;
            default:
                w64Var.n0(e27Var, j17Var, arrayList);
                return;
        }
    }
}
