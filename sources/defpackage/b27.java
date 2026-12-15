package defpackage;

import java.util.ArrayList;
public final class b27 implements Runnable {
    public final byte a;
    public final v64 b;
    public final i17 c;
    public final ArrayList d;
    public final d27 e;

    public b27(d27 d27Var, v64 v64Var, i17 i17Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = d27Var;
        this.b = v64Var;
        this.c = i17Var;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        i17 i17Var = this.c;
        d27 d27Var = this.e;
        v64 v64Var = this.b;
        switch (b) {
            case 0:
                v64Var.n0(d27Var, i17Var, arrayList);
                return;
            default:
                v64Var.n0(d27Var, i17Var, arrayList);
                return;
        }
    }
}
