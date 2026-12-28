package defpackage;

import java.util.ArrayList;
public final class c27 implements Runnable {
    public final byte a;
    public final yd3 b;
    public final j17 c;
    public final ArrayList d;
    public final e27 e;

    public c27(e27 e27Var, yd3 yd3Var, j17 j17Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = e27Var;
        this.b = yd3Var;
        this.c = j17Var;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        j17 j17Var = this.c;
        e27 e27Var = this.e;
        yd3 yd3Var = this.b;
        switch (b) {
            case 0:
                yd3Var.w0(e27Var, j17Var, arrayList);
                return;
            default:
                yd3Var.w0(e27Var, j17Var, arrayList);
                return;
        }
    }
}
