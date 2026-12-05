package defpackage;

import android.content.Context;
public final class r09 extends d2b {
    public final byte u3;
    public final s09 v3;

    public r09(s09 s09Var, Context context, int i, long j, hvb hvbVar, byte b) {
        super(context, i, j, hvbVar, null);
        this.u3 = b;
        this.v3 = s09Var;
    }

    @Override
    public final c41 j() {
        byte b = this.u3;
        s09 s09Var = this.v3;
        switch (b) {
            case 0:
                return c41.b0(s09Var.a.a);
            case 1:
                return c41.b0(s09Var.a.a);
            default:
                return c41.b0(s09Var.a.a);
        }
    }
}
