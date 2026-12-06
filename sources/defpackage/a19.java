package defpackage;

import android.content.Context;
public final class a19 extends m2b {
    public final byte u3;
    public final b19 v3;

    public a19(b19 b19Var, Context context, int i, long j, nvb nvbVar, byte b) {
        super(context, i, j, nvbVar, null);
        this.u3 = b;
        this.v3 = b19Var;
    }

    @Override
    public final h41 j() {
        byte b = this.u3;
        b19 b19Var = this.v3;
        switch (b) {
            case 0:
                return h41.b0(b19Var.a.a);
            case 1:
                return h41.b0(b19Var.a.a);
            default:
                return h41.b0(b19Var.a.a);
        }
    }
}
