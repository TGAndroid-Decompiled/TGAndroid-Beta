package defpackage;

import android.content.Context;
public final class iz8 extends p0b {
    public final byte u3;
    public final jz8 v3;

    public iz8(jz8 jz8Var, Context context, int i, long j, rtb rtbVar, byte b) {
        super(context, i, j, rtbVar, null);
        this.u3 = b;
        this.v3 = jz8Var;
    }

    @Override
    public final b41 j() {
        byte b = this.u3;
        jz8 jz8Var = this.v3;
        switch (b) {
            case 0:
                return b41.b0(jz8Var.a.a);
            case 1:
                return b41.b0(jz8Var.a.a);
            default:
                return b41.b0(jz8Var.a.a);
        }
    }
}
